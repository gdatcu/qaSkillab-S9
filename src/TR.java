// Fisier: TestRunner.java
import java.util.ArrayList;
import java.util.List;

public class TR {
    public static void main(String[] args) {
        // Creăm o listă de teste. Observă cum folosim tipul abstract BaseTest.
        List<BaseTest> testSuite = new ArrayList<>();

        testSuite.add(new ApiTest("API-Login-01"));
        testSuite.add(new UiTest("UI-HomePage-Verification-01"));
        testSuite.add(new ApiTest("API-GetUser-02"));

        System.out.println("--- START RULARE SUITĂ DE TESTE ---\n");

        // Polimorfism: iterăm prin listă și apelăm aceleași metode pe obiecte diferite
        for (BaseTest test : testSuite) {
            test.setup();
            test.execute(); // Aici JVM decide ce versiune de execute() să apeleze!
            test.teardown();
            System.out.println(); // Linie goală pentru lizibilitate
        }

        System.out.println("--- SFÂRȘIT RULARE SUITĂ DE TESTE ---");
    }
}