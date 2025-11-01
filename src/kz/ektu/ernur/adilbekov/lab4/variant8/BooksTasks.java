package kz.ektu.ernur.adilbekov.lab4.variant8;
import java.util.*;
public class BooksTasks {
    public static void main(String[] args) {
        ArrayList<String> books = new ArrayList<>(Arrays.asList(
                "Война и мир — Лев Толстой",
                "Анна Каренина — Лев Толстой",
                "Преступление и наказание — Федор Достоевский",
                "Идиот — Федор Достоевский",
                "Мастер и Маргарита — Михаил Булгаков",
                "Собачье сердце — Михаил Булгаков",
                "Отцы и дети — Иван Тургенев",
                "Евгений Онегин — Александр Пушкин",
                "Капитанская дочка — Александр Пушкин",
                "Мертвые души — Николай Гоголь"
        ));
        Map<String, List<String>> authorBooks = new HashMap<>();
        for (String entry : books) {
            String[] parts = entry.split("—");
            if (parts.length == 2) {
                String title = parts[0].trim();
                String author = parts[1].trim();

                authorBooks.putIfAbsent(author, new ArrayList<>());
                authorBooks.get(author).add(title);
            }}
        System.out.println("Авторы с более чем одной книгой:");
        for (Map.Entry<String, List<String>> entry : authorBooks.entrySet()) {
            if (entry.getValue().size() > 1) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }}
        // 2
        List<String> titles = new ArrayList<>();
        for (String entry : books) {
            String[] parts = entry.split("—");
            if (parts.length == 2) {
                String title = parts[0].trim().toLowerCase();
                titles.add(title);
            }}
        Collections.sort(titles);
        System.out.println("\nОтсортированные названия книг:");
        for (String title : titles) {
            System.out.println(title);
        }}}
