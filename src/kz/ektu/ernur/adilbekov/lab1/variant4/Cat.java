package kz.ektu.ernur.adilbekov.lab1.variant4;

public class Cat extends Animal implements Adoptable {
    public Cat(String name, int age) {
        super(name, age, "Кошка");
    }

    @Override
    public void adopt() {
        System.out.println(getName() + " теперь в новой семье");
    }
}
