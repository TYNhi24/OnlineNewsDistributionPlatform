package news;

public class TechNews extends News{
	public TechNews(String title, String content) {
        this.title = title;
        this.content = content;
    }

    @Override
    public void display() {
        System.out.println("[Tech] " + title + ": " + content);
    }

}
