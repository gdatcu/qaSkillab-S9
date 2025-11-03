// Fisier: TestExecution.java
public class TestExecution {
    public static void main(String[] args) {
        // Crearea unei instanțe a clasei Browser
        Browser chrome = new Browser("Chrome", 108);

        // Apelarea metodei publice
        chrome.displayInfo(); // Output: Browser: Chrome, Versiune: 108
//        chrome.name = "Ionel";
        chrome.displayInfo(); // Output: Browser: Chrome, Versiune: 108

        chrome.setName("Ch");
        chrome.displayInfo(); // Output: Browser: Chrome, Versiune: 108

        chrome.setName("Chr");
        chrome.displayInfo(); // Output: Browser: Chrome, Versiune: 108



    }
}