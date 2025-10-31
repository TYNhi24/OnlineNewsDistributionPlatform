package news;

public class SportsNews extends News{
	public SportsNews(String title, String content) {
        this.title = title;
        this.content = content;
    }

    @Override
    public void display() {
        System.out.println("[Sports] " + title + ": " + content);
    }

}
