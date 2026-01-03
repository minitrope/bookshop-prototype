package dev.romaingauthier.bookshop.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.romaingauthier.bookshop.model.Book;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.List;

@Service
public class BookJsonLoader {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<Book> loadBooks(String resourcePath) {
        try (InputStream is = new ClassPathResource(resourcePath).getInputStream()) {

            List<Book> books = this.objectMapper.readValue(
                    is,
                    new TypeReference<>() {}
            );

            return books;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load books.json", e);
        }
    }
}
