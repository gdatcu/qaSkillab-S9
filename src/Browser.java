// Fisier: Browser.java
public class Browser {
    private String name;
    private int version;

    public Browser(String name, int version) {
        this.name = name;
        this.version = version;
    }

//    public String getName() {
//        return this.name;
//    }
//
//    public int getVersion() {
//        return this.version;
//    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name.length() > 2) {
            this.name = name;
        } else System.out.println("Numele trebuie sa aiba minimum 3 caractere.");
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public void displayInfo() {
        System.out.println("Browser: " + this.name + ", Versiune: " + this.version);
    }
}