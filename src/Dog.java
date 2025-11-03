public class Dog extends Animal{

    public Dog(String tip) {
        super(tip);
    }

    @Override
    public void makeNoise() {
        System.out.println("Catelul face zgomot: Ham-Ham");
    }

}
