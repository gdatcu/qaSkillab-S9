public class UiInteraction {

    public static void main(String[] args) {
        // Ambele obiecte, deși diferite, pot fi tratate ca "Clickable"
        Clickable loginButton = new Button("Login");
        Clickable forgotPasswordLink = new Hyperlink("/forgot-password", "Am uitat parola");

        performClick(loginButton);
        performClick(forgotPasswordLink);
    }

    // Această metodă acceptă ORICE obiect care implementează interfața Clickable!
    public static void performClick(Clickable element) {
        System.out.println("Elementul are textul: '" + element.getText() + "'");
        element.click(); // Apelăm metoda definită în contract
    }
}