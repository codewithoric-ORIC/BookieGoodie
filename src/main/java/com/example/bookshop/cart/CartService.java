package com.example.bookshop.cart;

import com.example.bookshop.book.Book;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;


@Service
@SessionScope
public class CartService {

    private Set<CartItem> cartItems = new HashSet<>();

    public void addToCart(Book book) {
        cartItems.add(toCartItem(book));
    }

    public Set<CartItem> getCartItems() {
        return cartItems;
    }

    public void remove(long id) {
        cartItems = cartItems.stream()
                .filter(item -> item.getId() != id)
                .collect(Collectors.toCollection(HashSet::new));
    }

    public double getCartTotal() {
        return cartItems.stream()
                .mapToDouble(CartItem::getPrice)
                .sum();
    }
	
	private CartItem toCartItem(Book book) {
        return new CartItem(
          book.getId(),
          book.getImageUrl(),
          book.getTitle(),
          book.getPrice(),
          "%s %s".formatted(
                  book.getAuthor().getFirstName(),
                  book.getAuthor().getLastName()
          ),
          book.getCategory().getCategoryName()
        );
    }

}
