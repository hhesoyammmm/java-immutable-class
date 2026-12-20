package ru.aston.hometask;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        try {
            System.out.println("Студенты и год выпуска первой подходящей книги:");

            System.out.println(
                    StudentFileReader.readStudents().stream()
                            .peek(System.out::println)
                            .map(Student::getBooks)
                            .flatMap(List::stream)
                            .sorted(Comparator.comparingInt(Book::getPages))
                            .distinct()
                            .filter(book -> book.getYear() > 2000)
                            .limit(3)
                            .map(Book::getYear)
                            .findFirst()
                            .map(year -> "Год выпуска найденной книги: " + year)
                            .orElse("Книги, выпущенной после 2000 года, не найдено.")
            );

        } catch (IOException e) {
            System.out.println("Ошибка чтения JSON-файла: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка в данных: " + e.getMessage());
        }
    }
}
