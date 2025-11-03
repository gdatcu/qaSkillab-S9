// Fisier: BaseTest.java
public abstract class BaseTest implements Testable {
    // Încapsulare: câmpul este privat
    private String testName;

    public BaseTest(String testName) {
        this.testName = testName;
    }

    // Metodă concretă, comună tuturor copiilor
    public void setup() {
        System.out.println("[" + testName + "] SETUP: Se pregătește mediul de test.");
    }

    // Metodă concretă, comună
    public void teardown() {
        System.out.println("[" + testName + "] TEARDOWN: Se curăță resursele.");
    }

    // Getter pentru a accesa câmpul privat
    public String getTestName() {
        return testName;
    }

    // Metoda execute() din interfață rămâne neimplementată, forțând copiii să o definească
    public abstract void execute();
}

