public class Animal {
    private String tip;

    public Animal(String tip) {
        this.tip = tip;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public void makeNoise() {
        System.out.println("Animalul face zgomot...");
    }
}
