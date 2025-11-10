package com.nareshit.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nareshit.entity.Customer;
import com.nareshit.model.ResponseMessage;
import com.nareshit.service.CustomerService;
import com.nareshit.utility.Constants;


@RestController
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	
	@PostMapping("/customersave")
	public ResponseEntity<ResponseMessage> createCustomer(@RequestBody Customer customer){
		
		if(customer.getEmail()==null||customer.getEmail().isEmpty()||
				customer.getName()==null||customer.getName().isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_GATEWAY,Constants.FAILED,"email and name cannot be empty" ));
			
		}
		Customer insertCustomer = customerService.insertCustomers(customer);
		if(insertCustomer != null) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED,Constants.SUCCESS,"Customer create Successfully",insertCustomer));
			
		}else {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,Constants.FAILED,"Customer creation failed",insertCustomer));
		}
		
	}
	
	@PutMapping("/customerupdate")
	public ResponseEntity<ResponseMessage> updateCustomer(@RequestBody Customer customer) {

	        if (customer.getName() == null || customer.getName().isEmpty() ||
	            customer.getEmail() == null || customer.getEmail().isEmpty()) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                                 .body(new ResponseMessage(HttpStatus.BAD_REQUEST.value(), Constants.FAILED, "Email and name cannot be empty"));
	        }

	        if (customer.getId() == null) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                                 .body(new ResponseMessage(HttpStatus.BAD_REQUEST.value(), Constants.FAILED, "Customer ID is required for update"));
	        }

	        Customer updatedCustomer = customerService.updateCustomer(customer);
	        return ResponseEntity.ok(new ResponseMessage(HttpStatus.OK.value(), Constants.SUCCESS, "Customer updated successfully", updatedCustomer));

	    } 
	
	@GetMapping("/customerDetailsById/{id}")
	public ResponseEntity<ResponseMessage> customerDetailsById(@PathVariable Long id){
		Customer customerById = customerService.getCustomerById(id);
		return ResponseEntity.status(HttpStatus.OK.value()).body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCCESS,"Customer Found Successfully",customerById));
	}
	
	@PostMapping("/customerSaveOrUpdate")
	public ResponseEntity<ResponseMessage> saveOrUpdate(@RequestBody Customer customer){
			if(customer.getEmail()==null || customer.getEmail().isEmpty()||
					customer.getName()==null|| customer.getName().isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).
						body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,"Email and name cannot be empty"));
			}
			if(customer.getId()==null) {
				Customer saveOrUpdateCustomers = customerService.saveOrUpdateCustomers(customer);
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED,Constants.SUCCESS,"Customer Save Successfully",saveOrUpdateCustomers));
			}else {
				Customer saveOrUpdateCustomers = customerService.saveOrUpdateCustomers(customer);
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCCESS, "Customer Update Successfully",saveOrUpdateCustomers));
			}
			
	}
	
	@GetMapping("/getAllCustomersDetails")
	public ResponseEntity<ResponseMessage> getAllCustomers(){
		List<Customer> byAllCustomers = customerService.getByAllCustomer();
		System.out.println("byAllCustomers :"+byAllCustomers );
		if(!(byAllCustomers.isEmpty())) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_ACCEPTED,Constants.SUCCESS,"All Customer Details",byAllCustomers));
		}else {
			System.out.println("CustomerController.getAllCustomers()");
			return new ResponseEntity<ResponseMessage>(new ResponseMessage(HttpURLConnection.HTTP_NOT_FOUND,Constants.FAILED ,"Customer not found"),HttpStatus.NOT_ACCEPTABLE );
	             
		}
	}

		
	
	@PostMapping("/getallcustomerwithpage")
	public ResponseEntity<ResponseMessage> getAllCustomerWIthPage(
	        @RequestParam int page,
	        @RequestParam int size,
	        @RequestParam String sortField,
	        @RequestParam String sortOrder) {

	    Page<Customer> customersPage = customerService.getAllCustomersWithPage(page, size, sortField, sortOrder);

	    if (!customersPage.isEmpty()) {
	        return ResponseEntity.ok(
	                new ResponseMessage(
	                        HttpURLConnection.HTTP_ACCEPTED,
	                        Constants.SUCCESS,
	                        "All Customer Details (Paginated)",
	                        customersPage.getContent()
	                )
	        );
	    } else {
	        return new ResponseEntity<>(
	                new ResponseMessage(
	                        HttpURLConnection.HTTP_NOT_FOUND,
	                        Constants.FAILED,
	                        "No Customers Found"
	                ),
	                HttpStatus.NOT_ACCEPTABLE
	        );
	    }
	}


}
