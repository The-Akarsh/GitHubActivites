import com.google.gson.annotations.SerializedName;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class GitHubEvent {
    /** Represents Type of event (eg: PushEvent,WatchEvent,...)*/
    @SerializedName("type")
    private String eventType;

    /** Contains timestamp of event occurrence*/
    @SerializedName("created_at")
    private String createdAt;
    /** Repository*/

    private Repo repo;

    public String getCreatedAt() {
        return createdAt;
    }
    public String getFormattedTime(){
        ZonedDateTime dateTime = ZonedDateTime.parse(createdAt).withZoneSameInstant(ZoneId.systemDefault());
//        ZonedDateTime localTime =
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd h:mm:ss a z");
        return dateTime.format(formatter);
    }
    public String getRepoName() {
        return repo != null ? repo.name : "Unknown Repository";
    }

    public String getRepoURL(){
        return repo != null ? repo.url : "";
    }


    public String getEventType() {
        return eventType;
    }

    private static class Repo {
        public String name;
        public String url;
    }

}
