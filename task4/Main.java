package task4;


public class Main {
    public static void main(String[] args) {
        try {
            Animal animal = new Animal("Pambiq", "Kanan", 5);
            System.out.println(animal);

            Dog dog = new Dog("Bozqurd", "Kanan", 3, "German Shepherd");
            System.out.println(dog);

            // Testing equals method
            Dog anotherDog = new Dog("Bozqurd", "Kanan", 3, "German Shepherd");
            Dog differentDog = new Dog("Bozqurd", "Kanan", 4, "German Shepherd");
            System.out.println("Are the two dogs equal? " + dog.equals(anotherDog));
            System.out.println("Are the two dogs equal? " + dog.equals(differentDog));

            // Testing age validation
            animal.setAge(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught an exception: " + e.getMessage());
        }
    }
}
