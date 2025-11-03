public class Pisica extends Animal{

    public Pisica(String tip){
        super(tip);
    }

    @Override
    public void makeNoise() {
        System.out.println("Pisica face zgomot: Miau-Miau");
    }
}
