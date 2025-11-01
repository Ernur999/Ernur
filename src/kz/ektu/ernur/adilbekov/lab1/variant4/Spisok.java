package kz.ektu.ernur.adilbekov.lab1.variant4;

import java.util.*;

public class Spisok {
    private List<Animal> allAnimals = new ArrayList<>();
    private List<Animal> adoptedList = new ArrayList<>();

    public Spisok() {

        allAnimals.addAll(Arrays.asList(
                new Dog("Тарзан", 3),
                new Cat("Мурка", 2),
                new Dog("Рекс", 5),
                new Cat("Снежок", 1),
                new Dog("Тузик", 4),
                new Cat("Луна", 3),
                new Dog("Дружок", 2),
                new Cat("Белка", 4),
                new Dog("Актос", 6),
                new Cat("Киса", 2),
                new Dog("Шарик", 1),
                new Cat("Мысык", 5),
                new Dog("Гром", 7),
                new Cat("Мысык2", 3),
                new Dog("Ит", 2)
        ));
    }
    public List<Animal> getAnimals() {
        return allAnimals;
    }

    public void filterByType(String type) {
        System.out.println("\nЖивотные типа: " + type);
        boolean found = false;
        for (Animal a : allAnimals) {
            if (a.getType().equalsIgnoreCase(type)) {
                System.out.println(a);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Нет животных данного типа.");
        }
    }

    public void adoptAnimal(String name) throws AnimalnotFound {
        Animal foundAnimal = null;
        for (Animal a : allAnimals) {
            if (a.getName().equalsIgnoreCase(name)) {
                foundAnimal = a;
                break;
            }
        }

        if (foundAnimal == null) {
            throw new AnimalnotFound("Животное с именем " + name + " не найдено!");
        }

        ((Adoptable) foundAnimal).adopt();
        adoptedList.add(foundAnimal);
        allAnimals.remove(foundAnimal);
    }

    public void showAdopted() {
        if (adoptedList.isEmpty()) {
            System.out.println("Ещё никто не был усыновлён.");
        } else {
            System.out.println("\nУсыновлённые животные:");
            for (Animal a : adoptedList) {
                System.out.println(a);
            }
        }
    }
}
