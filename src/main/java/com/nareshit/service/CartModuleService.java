package com.nareshit.service;

import java.util.List;

import com.nareshit.entity.CartModule;

public interface CartModuleService {

	public CartModule addToCart(Long customerId, Long bookId, int quantity);

	public void deleteToCart(Long id);

	public CartModule updateToCart(Long id, int newQuantity);

	public List<CartModule> getAllItemInCart();
	
	

}
