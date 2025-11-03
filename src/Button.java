// Fisier: Button.java
public class Button implements Clickable {
    private String label;

    public Button(String label) {
        this.label = label;
    }

    // Suntem OBLIGAȚI să implementăm ambele metode din interfață
    @Override
    public void click() {
        System.out.println("S-a apăsat butonul cu textul: '" + this.label + "'");
    }

    @Override
    public String getText() {
        return this.label;
    }
}