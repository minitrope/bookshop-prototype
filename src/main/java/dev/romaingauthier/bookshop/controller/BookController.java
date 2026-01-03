package dev.romaingauthier.bookshop.controller;

import dev.romaingauthier.bookshop.model.Book;
import dev.romaingauthier.bookshop.model.Category;
import dev.romaingauthier.bookshop.service.BookCoverGenerator;
import dev.romaingauthier.bookshop.service.BookService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class BookController {

    private final BookService bookService;
    private final BookCoverGenerator coverGenerator;

    public BookController(BookService bookService, BookCoverGenerator coverGenerator) {
        this.bookService = bookService;
        this.coverGenerator = coverGenerator;
    }

    @GetMapping("/books")
    public String bookList(
            @RequestParam(
                    value = "category",
                    required = false
            ) Category category,
            @RequestParam(
                    value = "sortBy",
                    required = false,
                    defaultValue = "title"
            ) String sorting,
            @RequestParam(
                    value = "minPrice",
                    required = false
            ) BigDecimal minPrice,
            @RequestParam(
                    value = "maxPrice",
                    required = false
            ) BigDecimal maxPrice,
            @RequestParam(
                    value="q",
                    required = false
            ) String searchQuery,
            Model model) {

        List<Book> books = bookService.find()
                .byCategory(category)
                .priceBetween(minPrice, maxPrice)
                .searchByText(searchQuery)
                .sortBy(sorting, true)
                .execute();

        model.addAttribute("categories", Category.values());

        model.addAttribute("books", books);
        model.addAttribute("category", category);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);

        model.addAttribute("sortBy", sorting);
        model.addAttribute("searchQuery", searchQuery);

        return "bookList";
    }

    @GetMapping("/books/{id}/cover")
    public ResponseEntity<byte[]> cover(@PathVariable Long id) {
        Book book = bookService.findById(id).orElseThrow();
        byte[] image = coverGenerator.generateCover(book.getTitle());

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(image);
    }

    @GetMapping("/books/{id}")
    public String book(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id).orElseThrow();
        model.addAttribute("book", book);
        return "book";
    }

}
