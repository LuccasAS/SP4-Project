package io.github.service;

import java.util.Arrays;
import java.util.List;

public class WordService {

    private static final String BASE_URL = "https://random-word-api.herokuapp.com/word?";

    private final HttpService http;

    public WordService(HttpService http) {
        this.http = http;
    }

    private String buildWordUrl(int amount, String difficulty) {
        String url = BASE_URL + "number=" + amount;
        if (difficulty != null && !difficulty.isEmpty()) {
            url += "&diff=" + difficulty;
        }
        return url;
    }

    public List<String> getWords(int amount, String difficulty) throws Exception {
        String json = http.get(buildWordUrl(amount, difficulty));
        String[] words = http.getGson().fromJson(json, String[].class);

        if (words == null || words.length == 0) {
            throw new RuntimeException("No words returned from the word API.");
        }
        return Arrays.asList(words);
    }

    public String getRandomWord(String difficulty) throws Exception {
        return getWords(1, difficulty).get(0);
    }

    public String getRandomWord() throws Exception {
        return getRandomWord(null);
    }
}
