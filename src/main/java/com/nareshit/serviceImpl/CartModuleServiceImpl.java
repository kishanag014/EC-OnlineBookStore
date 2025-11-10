package com.nareshit.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nareshit.entity.BooksModule;
import com.nareshit.entity.CartModule;
import com.nareshit.entity.Customer;
import com.nareshit.exception.BookIdNotFoundException;
import com.nareshit.exception.CartItemNotFoundWithId;
import com.nareshit.exception.CustomerNotFoundException;
import com.nareshit.repository.BooksModuleRepo;
import com.nareshit.repository.CartModuleRepo;
import com.nareshit.repository.CustomerRepo;
import com.nareshit.service.CartModuleService;
@Service
public class CartModuleServiceImpl implements CartModuleService {
	@Autowired
	private CartModuleRepo cartModuleRepo ;
	@Autowired
	private CustomerRepo customerRepo;
	@Autowired
	private BooksModuleRepo booksModuleRepo;
	@Override
	public CartModule addToCart(Long customerId, Long bookId, int quantity) {
		Customer  customer =   customerRepo.findById(customerId).orElseThrow(()->new CustomerNotFoundException("Customer id not Found"));
		BooksModule bookModule = booksModuleRepo.findById(bookId).orElseThrow(()->new BookIdNotFoundException("Book id not Found"));
		CartModule cartItem = cartModuleRepo.findByCustomerAndBooksModule(customer,bookModule);
		if(cartItem!=null) {
			cartItem.setQuantity(cartItem.getQuantity()+quantity);
		}else {
			cartItem = new CartModule(quantity,bookModule,customer);
		}
		cartItem.setTotalPrice(cartItem.getQuantity()*bookModule.getPrice());
		cartModuleRepo.save(cartItem);
		return cartItem;
	}
	@Override
	public void deleteToCart(Long id) {
		CartModule cartItem = cartModuleRepo.findById(id)
		.orElseThrow(()->new CartItemNotFoundWithId("Cart item not found with ID: " + id));
		
		cartModuleRepo.delete(cartItem);
		
	}
	@Override
	public CartModule updateToCart(Long id, int newQuantity) {
		CartModule cartItem = cartModuleRepo.findById(id)
		.orElseThrow(()->new CartItemNotFoundWithId("Cart item not found with ID: "+ id));
		
		cartItem.setQuantity(newQuantity);
		
		if(cartItem.getBooksModule()!=null) {
			double newTotal = cartItem.getBooksModule().getPrice() *newQuantity;
			cartItem.setTotalPrice(newTotal);
		}
		cartItem.setUpdatedDate(LocalDateTime.now());
		return cartModuleRepo.save(cartItem);		
	}

	@Override
	public List<CartModule> getAllItemInCart() {

		return cartModuleRepo.findAll();

	}
}
