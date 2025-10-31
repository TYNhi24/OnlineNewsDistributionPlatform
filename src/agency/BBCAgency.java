package agency;
import news.*;

public class BBCAgency extends NewsAgency{
	@Override
    protected News createNews(String type, String title, String content) {
        if (type.equalsIgnoreCase("politics"))
            return new PoliticsNews(title, "[BBC Style] " + content);
        if (type.equalsIgnoreCase("sports"))
            return new SportsNews(title, "[BBC Style] " + content);
        return new TechNews(title, "[BBC Style] " + content);
    }
}
