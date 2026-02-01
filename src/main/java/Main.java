import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    private static HttpResponse<String> response;
    private GitHubEvent[] events;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String userName = "";
        if(args.length == 1){
            userName = args[0];
        } else if (args.length == 0) {
            System.out.println("---GitHub Activities---");
            while (true) {
                System.out.print("Enter your userName: ");
                userName = input.nextLine().trim();
                if(userName.isEmpty())
                    System.out.println("Error: Username is empty");
                else
                    break;
            }
        }
        else{
            System.err.println("Invalid Arguments");
            System.out.println("\t\tAccepts one argument: userName");
            System.out.println("\t\teg: Main UserName");
            System.exit(1);
        }
        input.close();
        int statusCode = fetch(userName);
        if(statusCode == 200){
            System.out.println("Successfully connected to GitHub!");
            Gson gson = new Gson();
            GitHubEvent[] events = gson.fromJson(response.body(), GitHubEvent[].class);
            printEvent(events);
        }
        else if(response.statusCode() == 404) {
            System.out.println("User not found!");
        }
        else {
            System.out.println("Error: Failed to fetch data. HTTP Status: " + response.statusCode());
        }
    }

    /**
     * Placeholder method to handle the API logic.
     *  @param userName The GitHub handle to query.
     */
    private static int fetch(String userName) {
//        System.out.println("Fetching recent activity for: " + userName + "...");
        String URL = "https://api.github.com/users/" + userName + "/events";
        try{
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            System.out.println("Connecting to GitHub...");
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e){
            System.err.println("An error occurred while connecting to the API: " + e.getMessage());
            return 0;
        }
        return response.statusCode();
    }

    private static void printEvent(GitHubEvent[] events) {
        System.out.println("---Events ---");
        System.out.printf("%-30s %-25s %-30s%n%n","Event time","Event type", "Repository");
        for (GitHubEvent event : events) {
            System.out.printf("%-30s %-25s %s (%s)%n",event.getFormatedTime()
                    ,event.getEventType()
                    ,event.getRepoName()
                    , event.getRepoURL());
        }
    }
}