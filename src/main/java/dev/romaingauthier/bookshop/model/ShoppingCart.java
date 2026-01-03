package dev.romaingauthier.bookshop.model;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@SessionScope
public class ShoppingCart {
    private Map<Long, CartItem> items = new HashMap<>();

    public void update(Book book, int quantity) {
        items.put (book.getId(), new CartItem(book, quantity));
    }

    public void remove(Book book) {
        items.remove(book.getId());
    }

    public List<CartItem> getItems() {
        return items.values().stream().toList();
    }
}