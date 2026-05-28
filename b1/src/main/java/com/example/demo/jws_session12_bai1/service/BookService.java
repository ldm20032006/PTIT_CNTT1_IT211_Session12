package com.example.demo.jws_session12_bai1.service;

import com.example.demo.jws_session12_bai1.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public BookService() {
        books.add(new Book(idGenerator.incrementAndGet(), "Clean Code", "Robert C. Martin", 450000.0));
        books.add(new Book(idGenerator.incrementAndGet(), "Effective Java", "Joshua Bloch", 520000.0));
    }

    public synchronized List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public synchronized Optional<Book> getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    public synchronized Book createBook(Book book) {
        Book createdBook = new Book(
                idGenerator.incrementAndGet(),
                book.getTitle(),
                book.getAuthor(),
                book.getPrice()
        );
        books.add(createdBook);
        return createdBook;
    }

    public synchronized Optional<Book> updateBook(Long id, Book book) {
        return getBookById(id)
                .map(existingBook -> {
                    existingBook.setTitle(book.getTitle());
                    existingBook.setAuthor(book.getAuthor());
                    existingBook.setPrice(book.getPrice());
                    return existingBook;
                });
    }

    public synchronized boolean deleteBook(Long id) {
        return books.removeIf(book -> book.getId().equals(id));
    }
}
