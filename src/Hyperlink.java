// Fisier: Hyperlink.java
public class Hyperlink implements Clickable {
    private String url;
    private String anchorText;

    public Hyperlink(String url, String text) {
        this.url = url;
        this.anchorText = text;
    }

    @Override
    public void click() {
        System.out.println("Se navighează la URL-ul: " + this.url);
    }

    @Override
    public String getText() {
        return this.anchorText;
    }
}