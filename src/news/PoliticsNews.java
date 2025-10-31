package news;

public class PoliticsNews extends News {
    public PoliticsNews(String title, String content) {
        this.title = title;
        this.content = content;
    }

    @Override
    public void display() {
        System.out.println("[Politics] " + title + ": " + content);
    }
}
