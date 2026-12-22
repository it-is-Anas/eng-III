package com.example.books.service;

import com.example.books.exception.BadRequestException;
import com.example.books.exception.NotFoundException;
import com.example.books.model.Book;
import com.example.books.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book addBook(Book book) {
        if (book == null) {
            throw new BadRequestException("Book payload must not be empty.");
        }
        if (book.getTitle() == null || book.getTitle().isBlank()) {
            throw new BadRequestException("Book title must not be empty.");
        }
        if (book.getAuthor() == null || book.getAuthor().isBlank()) {
            throw new BadRequestException("Book author must not be empty.");
        }

        book.setTitle(book.getTitle().trim());
        book.setAuthor(book.getAuthor().trim());
        if (book.getIsbn() != null) {
            book.setIsbn(book.getIsbn().trim());
        }

        return bookRepository.save(book);
    }

    @Override
    public void deleteBook(Long id) {
        boolean deleted = bookRepository.deleteById(id);
        if (!deleted) {
            throw new NotFoundException("Book with id " + id + " was not found.");
        }
    }
}
