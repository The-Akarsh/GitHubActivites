import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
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
                    System.out.println(Output.RED + "Error: Username is empty" + Output.RESET);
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
        HttpResponse<String> response = fetch(userName);
        if(response == null) return;

        if(response.statusCode() == 200){
            System.out.println(Output.GREEN + "Successfully connected to GitHub!" + Output.RESET);
            Gson gson = new Gson();
            GitHubEvent[] events = gson.fromJson(response.body(), GitHubEvent[].class);
            if(events.length == 0)
                System.out.println("No recent GitHub events found!");
            else
                Output.printEvent(events);
        }
        else if(response.statusCode() == 404) {
            System.out.println(Output.RED + "User" + userName +" not found. Please check spelling" + Output.RESET);
        }
        else if(response.statusCode() == 403) {
            String message =
                    """
                        GitHub rate limit reached.
                        GitHub only allows 60 requests per hour from unauthorised users
                        Please try again later""";
            System.err.println(Output.YELLOW + message +  Output.RESET);
        }
        else {
            System.err.println(Output.RED + "Error: Failed to fetch data. HTTP Status: " + response.statusCode() + Output.RESET);
        }
    }

    /**
     * Placeholder method to handle the API logic.
     *  @param userName The GitHub handle to query.
     */
    private static HttpResponse<String> fetch(String userName) {
        String URL = "https://api.github.com/users/" + userName + "/events";
        System.out.println("Connecting to GitHub...");
        try{
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            return response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e){
            System.err.println("Network Error: Unable to reach GitHub. Check your internet connection");
            return null;
        }
    }
}