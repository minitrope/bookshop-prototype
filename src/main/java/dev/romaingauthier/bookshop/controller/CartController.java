package dev.romaingauthier.bookshop.controller;

import dev.romaingauthier.bookshop.model.Book;
import dev.romaingauthier.bookshop.model.ShoppingCart;
import dev.romaingauthier.bookshop.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CartController {
    @Autowired
    private ShoppingCart cart;
    @Autowired
    private BookService bookService;

    @GetMapping("/cart")
    public String cartView(Model model) {
        model.addAttribute("cartItems", cart);
        model.addAttribute("cartTotal", 97);

        return "cart";
    }

    @PostMapping("/cart")
    public String cartUpdate(
            @RequestParam(
                    value = "bookId",
                    required=true
            )
            Long bookId,
            @RequestParam(
                    value="quantity",
                    required=true
            ) Integer quantity, Model model) {
        Book book = bookService.findById(bookId).orElseThrow();
        if (quantity == 0) {
            cart.remove(book);
        } else {
            cart.update(book, quantity);
        }

        model.addAttribute("cartItems", cart);
        model.addAttribute("cartTotal", 97);

        return "redirect:/cart";
    }
}
