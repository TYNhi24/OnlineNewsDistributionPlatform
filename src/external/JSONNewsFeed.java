package external;

public class JSONNewsFeed {
    public String fetchJSONNews(String type) {
        return "{ \"title\": \"" + type + " Headline\", \"content\": \"JSON API content for " + type + "\" }";
    }
}
