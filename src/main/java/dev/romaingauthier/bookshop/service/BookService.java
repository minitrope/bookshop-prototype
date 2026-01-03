package dev.romaingauthier.bookshop.service;

import dev.romaingauthier.bookshop.model.Book;
import dev.romaingauthier.bookshop.repository.BookQuery;
import dev.romaingauthier.bookshop.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> findAll() {
        return repository.findAll();
    }

    public Optional<Book> findById(Long id) {
        return repository.findById(id);
    }

    public BookQuery find()
    {
        return new BookQuery(repository);
    }
}