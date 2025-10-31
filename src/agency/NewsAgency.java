package agency;

import java.util.ArrayList;
import java.util.List;
import observer.Observer;
import observer.Subject;
import news.News;

public abstract class NewsAgency implements Subject {
    private List<Observer> observers = new ArrayList<>();
    protected News latestNews;

    @Override
    public void attach(Observer o) {
        observers.add(o);
    }

    @Override
    public void detach(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(latestNews);
        }
    }

    public void publishNews(String type, String title, String content) {
        latestNews = createNews(type, title, content);
        notifyObservers();
    }

    protected abstract News createNews(String type, String title, String content);
}
