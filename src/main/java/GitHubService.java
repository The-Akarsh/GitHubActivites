import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Service class responsible for communicating with the GitHub API.
 * This class handles the HTTP connection and JSON parsing.
 */
public class GitHubService {
    /** GitHub API URL*/
    private static final String API_URL = "https://api.github.com/users/%s/events";

    // We reuse the HTTP Client (good for performance)
    private final HttpClient client;
    private final Gson gson;

    public GitHubService() {
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    /**
     * Fetches events for a given user.
     * @param username The GitHub username.
     * @return An array of GitHubEvent objects, or null if an error occurs.
     * @throws IOException If network fails.
     * @throws InterruptedException If connection is interrupted.
     * @throws RuntimeException If the user is not found (404) or rate limited (403).
     */
    public GitHubEvent[] fetchEvents(String username) throws IOException, InterruptedException {
        // Format the URL safely
        String fullUrl = String.format(API_URL, username);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(fullUrl))
                .header("Accept", "application/json") // Good practice
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 404) {
            throw new IllegalArgumentException("User not found");
        }
        if (response.statusCode() == 403) {
            throw new RuntimeException("Rate limit exceeded");
        }
        if (response.statusCode() != 200) {
            throw new IOException("GitHub API returned error: " + response.statusCode());
        }

        return gson.fromJson(response.body(), GitHubEvent[].class);
    }
}

