package com.nareshit.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.nareshit.entity.Customer;

public interface CustomerService {
	public Customer  insertCustomers(Customer customer);

	public Customer updateCustomer(Customer customer);
	
	public Customer getCustomerById(Long id);

	public Customer saveOrUpdateCustomers(Customer customer);

	public List<Customer> getByAllCustomer();

	Page<Customer> getAllCustomersWithPage(int page, int size, String sortField, String sortOrder);

}
