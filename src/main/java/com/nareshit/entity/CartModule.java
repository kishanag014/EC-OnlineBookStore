package com.nareshit.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartModule {
	
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="quantity")
	private int quantity;
	
	@Column(name="totalPrice")
	private Double totalPrice;
	
	@ManyToOne
	@JoinColumn(name="book_id",updatable = false)
	private BooksModule booksModule; 
	
	@ManyToOne
	@JoinColumn(name="customer_id",updatable=false)
	private Customer customer;
	
	@CreationTimestamp
	@Column(name="createdDate",updatable = false)
	public LocalDateTime createdDate;
	
	@CreationTimestamp
	@Column(name="updatedDate",updatable = false)
	public LocalDateTime updatedDate;

	public CartModule(int quantity, BooksModule booksModule, Customer customer) {
		super();
		this.quantity = quantity;
		this.booksModule = booksModule;
		this.customer = customer;
	}
	
	

}
