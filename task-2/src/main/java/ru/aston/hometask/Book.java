package ru.aston.hometask;

import java.util.Objects;

public final class Book {

    private final String title;
    private final String author;
    private final int pages;
    private final int year;

    public Book(String title, String author, int pages, int year) {
        this.title = Objects.requireNonNull(title, "Название книги не должно быть null");
        this.author = Objects.requireNonNull(author, "Автор книги не должен быть null");

        if (title.isBlank() || author.isBlank()) {
            throw new IllegalArgumentException("Название и автор книги не должны быть пустыми");
        }
        if (pages <= 0) {
            throw new IllegalArgumentException("Количество страниц должно быть положительным");
        }
        if (year <= 0) {
            throw new IllegalArgumentException("Год выпуска должен быть положительным");
        }

        this.pages = pages;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    public int getYear() {
        return year;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }

        Book book = (Book) object;
        return pages == book.pages
                && year == book.year
                && title.equals(book.title)
                && author.equals(book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, pages, year);
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", pages=" + pages +
                ", year=" + year +
                '}';
    }
}
