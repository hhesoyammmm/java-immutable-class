package ru.aston.hometask;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class StudentFileReader {

    private StudentFileReader() {
    }

    public static List<Student> readStudents() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();

        try (InputStream inputStream = StudentFileReader.class.getResourceAsStream("/students.json")) {
            if (inputStream == null) {
                throw new IOException("Файл students.json не найден в resources");
            }

            JsonNode root = objectMapper.readTree(inputStream);

            if (root == null || !root.isArray()) {
                throw new IllegalArgumentException("Корень JSON должен быть массивом студентов");
            }

            List<Student> students = new ArrayList<>();

            for (JsonNode studentNode : root) {
                if (!studentNode.isObject()
                        || !studentNode.hasNonNull("name")
                        || !studentNode.get("name").isTextual()
                        || !studentNode.hasNonNull("books")
                        || !studentNode.get("books").isArray()) {
                    throw new IllegalArgumentException(
                            "У каждого студента должны быть текстовое поле name и массив books"
                    );
                }

                String studentName = studentNode.get("name").asText();
                List<Book> books = new ArrayList<>();

                for (JsonNode bookNode : studentNode.get("books")) {
                    if (!bookNode.isObject()
                            || !bookNode.hasNonNull("title")
                            || !bookNode.get("title").isTextual()
                            || !bookNode.hasNonNull("author")
                            || !bookNode.get("author").isTextual()
                            || !bookNode.hasNonNull("pages")
                            || !bookNode.get("pages").isIntegralNumber()
                            || !bookNode.get("pages").canConvertToInt()
                            || !bookNode.hasNonNull("year")
                            || !bookNode.get("year").isIntegralNumber()
                            || !bookNode.get("year").canConvertToInt()) {
                        throw new IllegalArgumentException(
                                "Некорректные данные книги у студента: " + studentName
                        );
                    }

                    String title = bookNode.get("title").asText();
                    String author = bookNode.get("author").asText();
                    int pages = bookNode.get("pages").asInt();
                    int year = bookNode.get("year").asInt();

                    books.add(new Book(title, author, pages, year));
                }

                students.add(new Student(studentName, books));
            }

            return List.copyOf(students);
        }
    }
}
