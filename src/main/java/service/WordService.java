package service;

import util.HttpService;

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

    public void test(){

    }


}
