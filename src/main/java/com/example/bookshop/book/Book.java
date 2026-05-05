package com.example.bookshop.book;

import com.example.bookshop.author.Author;
import com.example.bookshop.category.Category;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
public class Book {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(columnDefinition = "text")
	private String description;

	private String imageUrl;
	private int stocks;
	private String title;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "year_published")
	private LocalDate yearPublished;
	private double price;

	@JoinColumn(name = "category_id")
	@ManyToOne
	private Category category;

	@JoinColumn(name = "author_id")
	@ManyToOne
	private Author author;


}
