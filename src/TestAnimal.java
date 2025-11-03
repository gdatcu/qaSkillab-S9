public class TestAnimal {
    public static void main(String[] args) {
        Animal dog1 = new Dog("Amstaf");
        dog1.makeNoise(); // Animal care se comporta ca un catel

        Animal animal = new Animal("Animal generic");
        animal.makeNoise();

        Animal pisica = new Pisica("Siameza");
        pisica.makeNoise();
    }
}
