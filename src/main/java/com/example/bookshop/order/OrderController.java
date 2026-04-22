package com.example.bookshop.order;

import org.springframework.stereotype.Controller;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
class OrderController {
	
	private final OrderService orderService;

}
