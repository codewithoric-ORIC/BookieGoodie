package com.example.bookshop.book;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
class BookService {
	private final BookRepository bookRepository;
}
