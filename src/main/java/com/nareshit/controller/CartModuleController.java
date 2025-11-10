package com.nareshit.controller;

import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nareshit.entity.CartModule;
import com.nareshit.model.ResponseMessage;
import com.nareshit.service.CartModuleService;
import com.nareshit.utility.Constants;

@RestController
public class CartModuleController {

	@Autowired
	private CartModuleService cartModuleService;

	@PostMapping("/addCart")
	public ResponseEntity<ResponseMessage> addCart(@RequestParam Long customerId, @RequestParam Long bookId,
			@RequestParam int quantity) {
		try {
			CartModule toCart = cartModuleService.addToCart(customerId, bookId, quantity);
			if (toCart != null) {
				return ResponseEntity.status(HttpStatus.ACCEPTED)
						.body(new ResponseMessage(HttpsURLConnection.HTTP_ACCEPTED, Constants.SUCCESS,
								"book added successfully in the cart", toCart));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
						HttpsURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "books not added in the cart", toCart));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(
					HttpsURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal Server Error"));
		}
	}

	@DeleteMapping("/deleteCart/{id}")
	public ResponseEntity<ResponseMessage> deleteCart(@PathVariable Long id) {
		try {
			cartModuleService.deleteToCart(id);
			return ResponseEntity.status(HttpStatus.ACCEPTED).body(new ResponseMessage(HttpsURLConnection.HTTP_ACCEPTED,
					Constants.SUCCESS, "Cart item deleted successfully"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
					new ResponseMessage(HttpsURLConnection.HTTP_NOT_FOUND, Constants.FAILED, e.getLocalizedMessage()));
		}
	}
	
	@PostMapping("/updateCart")
	public ResponseEntity<ResponseMessage> updateCart(@RequestParam Long id,
			                                                                                                        @RequestParam int qunatity){
		try {
			CartModule cartModule = cartModuleService.updateToCart(id, qunatity);
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(new ResponseMessage(HttpsURLConnection.HTTP_OK,Constants.SUCCESS, "Upadate Successfully in cart module",cartModule));
			
		}catch(Exception e) {
			return  ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ResponseMessage(HttpsURLConnection.HTTP_NOT_FOUND, Constants.FAILED, e.getLocalizedMessage()));
		}
	}
	@GetMapping("/getAllDataInCart")
	public ResponseEntity<ResponseMessage> getAllDataInCart(){
		
		List<CartModule> itemInCart = cartModuleService.getAllItemInCart();
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(new ResponseMessage(HttpsURLConnection.HTTP_ACCEPTED,Constants.SUCCESS,"All Data in cart",itemInCart));
	
	}
}
