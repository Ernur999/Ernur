package kz.ektu.ernur.adilbekov.lab1.variant4;

import java.util.Scanner;
public class MainSpisok {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Spisok shelter = new Spisok();
        boolean running = true;
        while (running) {
            System.out.println("\n МЕНЮ ПРИЮТА ");
            System.out.println("1. Просмотреть всех животных");
            System.out.println("2. Фильтрация по типу");
            System.out.println("3. Усыновить животное");
            System.out.println("4. Список усыновлённых");
            System.out.println("5. Выход");
            System.out.print("Ваш выбор: ");
            try {
                int choice = Integer.parseInt(in.nextLine());
                switch (choice) {
                    case 1:
                        for (var animal : shelter.getAnimals()) {
                            System.out.println(animal);
                        }
                        break;
                    case 2:
                        System.out.print("Введите тип (Кошка/Собака): ");
                        String type = in.nextLine();
                        shelter.filterByType(type);
                        break;
                    case 3:
                        System.out.print("Введите имя животного для усыновления: ");
                        String name = in.nextLine();
                        try {
                            shelter.adoptAnimal(name);
                        } catch (AnimalnotFound ex) {
                            System.out.println("Ошибка: " + ex.getMessage());
                        }
                        break;
                    case 4:
                        shelter.showAdopted();
                        break;
                    case 5:
                        System.out.println("Выход из программы. До свидания!");
                        running = false;
                        break;
                    default:
                        System.out.println("Неверный пункт меню!");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Ошибка: нужно ввести число (1-5).");
            }
        }
    }
}
