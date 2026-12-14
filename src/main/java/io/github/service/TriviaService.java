package io.github.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import io.github.model.Question;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class TriviaService {

    private static final String BASE_URL = "https://opentdb.com/api.php?encode=url3986";
    private static final String TOKEN_URL = "https://opentdb.com/api_token.php";

    private static final long RATE_LIMIT_MS = 5000;

    private final HttpService http;
    private final List<Question> questions = new ArrayList<>();
    private String sessionToken;

    private final AtomicBoolean fetching = new AtomicBoolean(false);

    private volatile long lastQuestionRequestAt = 0;


    public TriviaService(HttpService http) {
        this.http = http;
    }

    public void requestToken() throws Exception {
        JsonObject root = http.getJson(TOKEN_URL + "?command=request");
        checkResponseCode(root.get("response_code").getAsInt());
        sessionToken = root.get("token").getAsString();
    }

    public void resetToken() throws Exception {
        if (sessionToken == null) {
            requestToken();
            return;
        }
        JsonObject root = http.getJson(TOKEN_URL + "?command=reset&token=" + sessionToken);
        checkResponseCode(root.get("response_code").getAsInt());
    }

    private String buildQuestionUrl(int amount, String difficulty, int categoryId) {
        String url = BASE_URL + "&amount=" + amount + "&token=" + sessionToken;
        if (difficulty != null && !difficulty.isEmpty()) {
            url += "&difficulty=" + difficulty;
        }
        if (categoryId != 0) {
            url += "&category=" + categoryId;
        }
        return url;
    }

    private static int codeOf(JsonObject root) {
        return root.get("response_code").getAsInt();
    }

    private long millisSinceLastRequest() {
        return System.currentTimeMillis() - lastQuestionRequestAt;
    }

    private void waitForRateLimit() throws InterruptedException {
        long wait = RATE_LIMIT_MS - millisSinceLastRequest();
        if (wait > 0) {
            Thread.sleep(wait);
        }
    }

    private JsonObject getQuestionsJson(int amount, String difficulty, int categoryId) throws Exception {
        waitForRateLimit();
        try {
            return http.getJson(buildQuestionUrl(amount, difficulty, categoryId));
        } finally {
            lastQuestionRequestAt = System.currentTimeMillis();
        }
    }

    private synchronized List<Question> snapshot() {
        return new ArrayList<>(questions);
    }

    public List<Question> fetchQuestions(int amount, String difficulty, int categoryId) throws Exception {
        if (!fetching.compareAndSet(false, true)) {
            return snapshot();
        }

        try {
            if (millisSinceLastRequest() < RATE_LIMIT_MS && !questions.isEmpty()) {
                return snapshot();
            }

            if (sessionToken == null) {
                requestToken();
            }

            JsonObject root = getQuestionsJson(amount, difficulty, categoryId);
            int code = codeOf(root);

            if (code == 5) {
                root = getQuestionsJson(amount, difficulty, categoryId);
                code = codeOf(root);
            }
            if (code == 3) {
                requestToken();
                root = getQuestionsJson(amount, difficulty, categoryId);
                code = codeOf(root);
            }
            if (code == 4) {
                resetToken();
                root = getQuestionsJson(amount, difficulty, categoryId);
                code = codeOf(root);
            }

            checkResponseCode(code);

            List<Question> fetched = new ArrayList<>();
            JsonArray results = root.getAsJsonArray("results");
            for (int i = 0; i < results.size(); i++) {
                Question q = http.getGson().fromJson(results.get(i), Question.class);
                q.decode();
                fetched.add(q);
            }

            synchronized (this) {
                questions.clear();
                questions.addAll(fetched);
            }
            return snapshot();
        } finally {
            fetching.set(false);
        }
    }

    private void checkResponseCode(int code) {
        switch (code) {
            case 1:
                throw new RuntimeException("(Code 1) No Results. The API doesn't have enough" +
                        " questions for your query. (Ex. Asking for 50 questions in a category that only has 20.)");
            case 2:
                throw new RuntimeException("(Code 2) Invalid Parameter. Arguments passed in aren't valid." +
                        " (Ex. Amount = Five)");
            case 3:
                throw new RuntimeException("(Code 3) Token Not Found. Session token does not exist.");
            case 4:
                throw new RuntimeException("(Code 4) Token Empty. Session token has returned all possible" +
                        " questions for the specified query. Resetting the token is necessary.");
            case 5:
                throw new RuntimeException("(Code 5) Rate Limit. Too many requests have occurred." +
                        " Each IP can only access the API once every 5 seconds.");
            default:
                break;
        }
    }
}