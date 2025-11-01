package kz.ektu.ernur.adilbekov.lab1.variant4;

public class Dog extends Animal implements Adoptable {
    public Dog(String name, int age) {
        super(name, age, "Собака");
    }

    @Override
    public void adopt() {
        System.out.println(getName() + " теперь в новой семье! 🐶");
    }
}