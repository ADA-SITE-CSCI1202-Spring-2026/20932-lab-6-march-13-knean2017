package task4;


public class Dog extends Animal {
    private String breed;

    public Dog(String animalName, String ownerName, int age, String breed) {
        super(animalName, ownerName, age);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "animalName='" + getAnimalName() + '\'' +
                ", ownerName='" + getOwnerName() + '\'' +
                ", age=" + getAge() +
                ", breed='" + breed + '\'' + '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Dog)) return false;

        Dog otherDog = (Dog) obj;
        return getAnimalName().equals(otherDog.getAnimalName()) &&
                getOwnerName().equals(otherDog.getOwnerName()) &&
                getAge() == otherDog.getAge() &&
                breed.equals(otherDog.breed);
    }
    
}
