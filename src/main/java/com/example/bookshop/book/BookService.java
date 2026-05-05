package com.example.bookshop.book;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
class BookService {
	private final BookRepository bookRepository;

	public List<Book> listAllBook() {
		return  bookRepository.findAll();
	}
	
	public Optional<Book> getBookById(Long id) {
		return bookRepository.findById(id);
	}

	public Book findBookById(long id) {
		return bookRepository.findById(id).get();
	}
}
