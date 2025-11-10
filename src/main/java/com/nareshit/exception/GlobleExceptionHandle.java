package com.nareshit.exception;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.nareshit.model.ErrorMessage;
import com.nareshit.utility.Constants;

@ControllerAdvice
public class GlobleExceptionHandle {

	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<Object> handleExceptionCustomerNotFound(CustomerNotFoundException ex) {
		List<String> details = new ArrayList<>();
		details.add("Error Details: CustomerNotFound");
		details.add("Error Message: " + ex.getLocalizedMessage());
		details.add("TimeStamp: " + System.currentTimeMillis());
		ErrorMessage errorMessage = new ErrorMessage(HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILURE,
				"Customer Not Found", details);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);

	}
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<Object> handleExceptionUserNotFound(UserNotFoundException ex) {
		Map<String,String> hm = new HashMap<>();
		hm.put("Error Details: ","UserNotFound");
		hm.put("Error Message: ",""+ex.getLocalizedMessage());
		hm.put("TimeStamp: ","" + System.currentTimeMillis());
		ErrorMessage errorMessage = new ErrorMessage(HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILURE,
				"User Not Found", hm);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);
		
	}
	
	@ExceptionHandler(InternalServerException.class)
	public ResponseEntity<Object> handleInternalServerException(InternalServerException ex){
		List<String> list = new ArrayList<>();
		list.add("Error Details: InternalServerException");
		list.add("Error Message: "+ex.getLocalizedMessage());
		list.add("TimeStamp: "+System.currentTimeMillis());
		ErrorMessage errorMessage = new ErrorMessage(HttpURLConnection.HTTP_INTERNAL_ERROR,Constants.FAILED,"Interal Server Error",list);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMessage);
	
	}
	
	@ExceptionHandler(BookIdNotFoundException.class)
	public ResponseEntity<Object> handleBookIdNotFoundException(BookIdNotFoundException ex){
		Map<String,String> hm = new HashMap<>();
		hm.put("Error Details: ","Book Id Not Found");
		hm.put("Error Message: ",""+ex.getLocalizedMessage());
		hm.put("TimeStamp: ","" + System.currentTimeMillis());
		ErrorMessage errorMessage = new ErrorMessage(HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILURE,
				"Book Id Not Found", hm);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);
		
	}

}
