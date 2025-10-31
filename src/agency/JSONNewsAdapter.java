package agency;

import external.JSONNewsFeed;
import news.*;

public class JSONNewsAdapter extends NewsAgency {
    private JSONNewsFeed feed = new JSONNewsFeed();

    @Override
    protected News createNews(String type, String title, String content) {
        String jsonData = feed.fetchJSONNews(type);
        return new TechNews("From JSON Feed: " + title, jsonData);
    }
}
