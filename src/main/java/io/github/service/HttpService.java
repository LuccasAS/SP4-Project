package io.github.service;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpService {

    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public String get(String url) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        return client.send(request, HttpResponse.BodyHandlers.ofString()).body();
    }

    public JsonObject getJson(String url) throws Exception {
        return gson.fromJson(get(url), JsonObject.class);
    }

    public Gson getGson() {
        return gson;
    }
}
