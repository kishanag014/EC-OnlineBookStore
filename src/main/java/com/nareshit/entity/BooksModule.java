package com.nareshit.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="books")
public class BooksModule {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name ="name")
	private String name;
	
	@Column(name="title")
	private String title;
	
	@Column(name="price")
	private Double price;
	
	@CreationTimestamp
	@Column(name="createdDate",updatable = false)
	public LocalDateTime createdDate;
	
	@CreationTimestamp
	@Column(name="updatedDate",updatable = false)
	public LocalDateTime updatedDate;

}
