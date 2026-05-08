package com.example.hcmk24cntt1_phanleduythinh_001.Reponsitory;

import com.example.hcmk24cntt1_phanleduythinh_001.Modal.Book;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {
    private final List<Book> books = new ArrayList<>();
    private Long currentId = 1L;
    public BookRepository() {
        save(new Book(null, "Đắc Nhân Tâm", "Nguyen Van A", 10, "Hiển thị hình ảnh"));
        save(new Book(null, "Truyện Kiều", "Tran Van B", 5, "Hiển thị hình ảnh"));
        save(new Book(null, "Harry Poter", "J.K.Rolling", 8, "Hiển thị hình ảnh"));
        save(new Book(null, "Liêu Trai Chí Dị", "Le Van C", 12, "Hiển thị hình ảnh"));
        save(new Book(null, "Thần học cơ bản", "Lm joseph", 3, "Hiển thị hình ảnh"));
    }
    public List<Book> findAll() {
        return books;
    }
    public List<Book> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return books;
        }
        String lowerKeyword = keyword.trim().toLowerCase();

        return books.stream()
                .filter(book ->
                        book.getTitle().toLowerCase().contains(lowerKeyword)
                                || book.getAuthor().toLowerCase().contains(lowerKeyword)
                )
                .toList();
    }
    public Optional<Book> findById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }
    public void save(Book book) {
        if (book.getId() == null) {
            book.setId(currentId++);
            books.add(book);
        } else {
            findById(book.getId()).ifPresent(existingBook -> {
                existingBook.setTitle(book.getTitle());
                existingBook.setAuthor(book.getAuthor());
                existingBook.setQuantity(book.getQuantity());
                existingBook.setCoverImage(book.getCoverImage());
            });
        }
    }
    public void deleteById(Long id) {
        books.removeIf(book -> book.getId().equals(id));
    }
}