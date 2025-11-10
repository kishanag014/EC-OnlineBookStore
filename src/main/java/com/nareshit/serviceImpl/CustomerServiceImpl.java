package com.nareshit.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.nareshit.entity.Customer;
import com.nareshit.exception.CustomerNotFoundException;
import com.nareshit.exception.InternalServerException;
import com.nareshit.repository.CustomerRepo;
import com.nareshit.service.CustomerService;
@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerRepo customerRepo;
	@Override
	public Customer insertCustomers(Customer customer) {
		try {
		return customerRepo.save(customer);
		}catch(Exception ex) {
			throw new InternalServerException("Internal Server Error: "+ex.getLocalizedMessage());
		}
	}
	@Override
	public Customer updateCustomer(Customer customer) {
		try {
			return customerRepo.save(customer);
			}catch(Exception ex) {
				throw new InternalServerException("Internal Server Error: "+ex.getLocalizedMessage());
			}
	}
	@Override
	public Customer saveOrUpdateCustomers(Customer customer){
		if(customer.getId()==null) {
			return customerRepo.save(customer);
		}else {
	        // Update existing customer
	        return customerRepo.findById(customer.getId())
	                .map(existing -> {
	                    existing.setName(customer.getName());
	                    existing.setEmail(customer.getEmail());
	                    // Add more fields as needed
	                    return customerRepo.save(existing);
	                })
	                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with ID: " + customer.getId()));
	    }
	}
	@Override
	public List<Customer> getByAllCustomer() {
	      List<Customer> allCustomer = customerRepo.findAll();
	      return allCustomer;
		
	}
	@Override
	public Customer getCustomerById(Long id){
	    return customerRepo.findById(id)
	        .orElseThrow(() -> new CustomerNotFoundException("Customer Not found for given id: " + id));
	}
	@Override
	public Page<Customer> getAllCustomersWithPage(int page, int size, String sortField, String sortOrder) {
		 Sort sort = sortOrder.equalsIgnoreCase("desc")
	                ? Sort.by(sortField).descending()
	                : Sort.by(sortField).ascending();

	        Pageable pageable = PageRequest.of(page, size, sort);
	        return customerRepo.findAll(pageable);
	}


}
