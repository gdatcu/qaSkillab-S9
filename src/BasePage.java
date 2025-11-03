public class BasePage {
    protected String driver; // protected pentru a fi vizibil în clasele copil

    public BasePage(String driver) {
        this.driver = driver;
        System.out.println("BasePage: Se inițializează driver-ul și se acceptă cookie-urile.");
    }

    public void navigateToFooterLink(String linkText) {
        System.out.println("Se navighează la link-ul '" + linkText + "' din footer.");
    }

    public void verifyPageElements() {
        System.out.println("Se verifică prezența header-ului și a footer-ului.");
    }
}