// Fisier: LoginPage.java - Clasa Copil
public class LoginPage extends BasePage {

    // Constructorul copilului TREBUIE să apeleze constructorul părintelui
    public LoginPage(String driver) {
//        System.out.println("This is the first....");
        super(driver); // Apel către constructorul din BasePage
        System.out.println("This is not the first....");

    }

    // Metodă specifică doar pentru LoginPage
    public void performLogin(String username, String password) {
        System.out.println("Se introduc datele de login și se apasă pe buton.");
    }

    @Override
    public void verifyPageElements() {
        super.verifyPageElements(); // Apelăm metoda părintelui pentru a verifica elementele comune
        System.out.println("Se verifică prezența câmpurilor de username și parolă.");
    }
}