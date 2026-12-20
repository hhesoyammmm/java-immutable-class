package ru.aston.hometask;

import java.util.List;
import java.util.Objects;

public final class Student {

    private final String name;
    private final List<Book> books;

    public Student(String name, List<Book> books) {
        this.name = Objects.requireNonNull(name, "Имя студента не должно быть null");
        Objects.requireNonNull(books, "Список книг не должен быть null");

        if (name.isBlank()) {
            throw new IllegalArgumentException("Имя студента не должно быть пустым");
        }
        if (books.size() < 5) {
            throw new IllegalArgumentException("У каждого студента должно быть минимум 5 книг");
        }

        // Список нельзя будет изменить через исходную коллекцию или геттер.
        this.books = List.copyOf(books);
    }

    public String getName() {
        return name;
    }

    public List<Book> getBooks() {
        return books;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }

        Student student = (Student) object;
        return name.equals(student.name) && books.equals(student.books);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, books);
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", books=" + books +
                '}';
    }
}
