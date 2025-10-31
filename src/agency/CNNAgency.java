package agency;

import news.News;
import news.PoliticsNews;
import news.SportsNews;
import news.TechNews;

public class CNNAgency extends NewsAgency {
	@Override
	protected News createNews(String type, String title, String content) {
        switch (type.toLowerCase()) {
            case "politics": return new PoliticsNews(title, content);
            case "sports": return new SportsNews(title, content);
            case "tech": return new TechNews(title, content);
            default: return null;
        }
    }
}
