package com.nareshit.exception;

public class CartItemNotFoundWithId  extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public CartItemNotFoundWithId() {
		super();
	}

	public CartItemNotFoundWithId(String msg) {
		super(msg);
	}
	
	

}
