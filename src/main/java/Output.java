public class Output {
    // ANSI Color Codes
    static final String RESET = "\u001B[0m";
    static final String RED = "\u001B[31m";
    static final String GREEN = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String CYAN = "\u001B[36m";
    static final String PURPLE = "\u001B[35m";

    static void printEvent(GitHubEvent[] events) {
        System.out.println("---Events ---");
        System.out.printf("%-30s %-25s %-30s%n%n","Event time","Event type", "Repository");
        for (GitHubEvent event : events) {
            System.out.printf("%-30s %-25s "+ PURPLE + "%s" + RESET+ " (%s)%n",event.getFormattedTime()
                    ,event.getEventType()
                    ,event.getRepoName()
                    , event.getRepoURL());
        }
    }
}
