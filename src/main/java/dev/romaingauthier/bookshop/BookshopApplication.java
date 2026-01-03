package dev.romaingauthier.bookshop;

import dev.romaingauthier.bookshop.model.Book;
import dev.romaingauthier.bookshop.repository.BookRepository;
import dev.romaingauthier.bookshop.service.BookJsonLoader;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class BookshopApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookshopApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(BookRepository repository, BookJsonLoader loader) {
        return args -> {
            repository.deleteAll();
            List<Book> books = loader.loadBooks("books.json");
            repository.saveAll(books);
        };
    }
}