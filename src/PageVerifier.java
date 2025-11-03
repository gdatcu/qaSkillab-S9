public class PageVerifier {
    public static void main(String[] args) {
        // O variabilă de tip BasePage poate referi un obiect LoginPage
        BasePage loginPage = new LoginPage("chrome_driver");

        // O variabilă de tip BasePage poate referi un obiect HomePage
        BasePage homePage = new HomePage("chrome_driver");

        // Polimorfism: aceeași metodă, rezultate diferite!
        System.out.println("--- Verificare Login Page ---");
        loginPage.verifyPageElements(); // Se va apela metoda din LoginPage

        System.out.println("\n--- Verificare Home Page ---");
        homePage.verifyPageElements(); // Se va apela metoda din HomePage
    }
}

