package com.kartersanamo.GithubUserActivityCLI;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.http.HttpResponse;

public class Main {

    private GithubService githubService;

    public Main() {
        githubService = new GithubService();
    }

    static void main(String[] args) {
        Main app = new Main();

        // Ensure they provided a username
        if (args.length == 0) {
            System.out.print("Usage: github-activity <github_username>");
            return;
        }

        String username = args[0];

        // Validate username
        if (!app.githubService.isValidUserName(username)) {
            System.out.println("Invalid username: " + username);
            return;
        }

        // Fetch recent activity
        HttpResponse<String> activity = app.githubService.getRecentActivity(username);
        if (activity == null) {
            System.out.println("Failed to fetch activity for user: " + username);
            return;
        }

        JSONArray events = new JSONArray(activity.body());

        // Ensure they have recent events
        if (events.isEmpty()) {
            System.out.println("No recent activity found for user: " + username);
            return;
        }

        // Print out the events
        System.out.println("Output:");
        for (int i = 0; i < events.length(); i++) {
            JSONObject event = events.getJSONObject(i);
            String formatted = formatEvent(event);
            System.out.println(" - " + formatted);
        }
    }

    // Helper method to format the event into a human-readable string
    private static String formatEvent(JSONObject event) {
        String type = event.getString("type");
        String actor = event.getJSONObject("actor").getString("login");
        String repo = event.getJSONObject("repo").getString("name");
        return String.format("%s initiated %s to %s", actor, type, repo);
    }
}
