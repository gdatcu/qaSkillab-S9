// Fisier: HomePage.java - O altă Clasă Copil
public class HomePage extends BasePage {

    public HomePage(String driver) {
        super(driver);
    }

    // Metodă specifică doar pentru HomePage
    public void searchForProduct(String productName) {
        System.out.println("Se caută produsul: '" + productName + "'.");
    }

    @Override
    public void verifyPageElements() {
        super.verifyPageElements();
        System.out.println("Se verifică prezența barei de căutare.");
    }
}