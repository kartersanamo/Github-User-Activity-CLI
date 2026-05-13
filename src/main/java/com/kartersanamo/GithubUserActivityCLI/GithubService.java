package com.kartersanamo.GithubUserActivityCLI;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GithubService {

    private static HttpClient httpClient;
    private static final String BASE_URL = "https://api.github.com/users/";

    public GithubService() {
        httpClient = HttpClient.newHttpClient();
    }

    public boolean isValidUserName(String username) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + username))
                .build();
        HttpResponse<String> response;
        try {
            response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );
        } catch (Exception e) {
            return false;
        }

        return response.statusCode() == 200;
    }

    public HttpResponse<String> getRecentActivity(String username) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + username + "/events"))
                .build();
        HttpResponse<String> response;
        try {
            response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );
        } catch (Exception e) {
            return null;
        }
        return response;
    }
}
