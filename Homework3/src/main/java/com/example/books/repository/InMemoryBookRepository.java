package com.example.books.repository;

import com.example.books.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryBookRepository implements BookRepository {

    private final List<Book> books = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public List<Book> findAll() {
        synchronized (books) {
            return new ArrayList<>(books);
        }
    }

    @Override
    public Book save(Book book) {
        book.setId(idGenerator.getAndIncrement());
        books.add(book);
        return book;
    }

    @Override
    public boolean deleteById(Long id) {
        synchronized (books) {
            return books.removeIf(book -> id.equals(book.getId()));
        }
    }
}
