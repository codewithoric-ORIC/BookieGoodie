package com.example.bookshop.cart;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode
@AllArgsConstructor
public class CartItem {

	long id;
	private String imageUrl;
	private  String title;
	private double price;
	private String authorName;
	private String categoryName;

}
