package com.example.bookshop.cart;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
class Cart {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	long id;

}
