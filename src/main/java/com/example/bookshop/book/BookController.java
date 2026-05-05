package com.example.bookshop.book;

import com.example.bookshop.cart.CartService;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/book")
public class BookController {

	private final BookService bookService;
	private final CartService cartService;

	// book/details?id=1
	@GetMapping("details")
	public String viewBookDetails(@Param("id") long id, Model model) {
		model.addAttribute("book", bookService.findBookById(id));
		return "book/book";
	}

	@GetMapping("/list-books")
	public String listAllBooks(Model model) {
		model.addAttribute("books", bookService.listAllBook());
		return "book/books";
	}
	
	@GetMapping("/{id}")
	public String getBookDetails(@PathVariable Long id, Model model) {
		return bookService.getBookById(id)
			.map(book -> {
				model.addAttribute("book", book);
				return "book/book";
			})
			.orElse("redirect:/book/list-books");
	}

	// book/add-cart?id=1
	@GetMapping("/add-cart")
	public String addToCart(@RequestParam("id") long id) {
		Book book = bookService.findBookById(id);
		cartService.addToCart(book);
		return "redirect:/book/details?id=" + id;
	}

	@ModelAttribute("cartSize")
	public int cartSize() {
		return cartService.getCartItems().size();
	}
	
}
