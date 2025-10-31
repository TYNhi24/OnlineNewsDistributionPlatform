package news;

public abstract class News {
    protected String title;
    protected String content;

    public abstract void display();

    public String getTitle() {
    	return title;
    }
    public String getContent() {
    	return content;
    }
}
