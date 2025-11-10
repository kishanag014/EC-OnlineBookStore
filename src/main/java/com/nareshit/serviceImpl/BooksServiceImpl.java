package com.nareshit.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.nareshit.entity.BooksModule;
import com.nareshit.exception.BookIdNotFoundException;
import com.nareshit.repository.BooksModuleRepo;
import com.nareshit.service.BooksService;

@Service
public class BooksServiceImpl implements BooksService {

	@Autowired
	BooksModuleRepo booksModuleRepo;

	@Override
	public BooksModule customerSaveBooks(BooksModule booksModule) {
		BooksModule bookModule = booksModuleRepo.save(booksModule);
		return bookModule;
	}

	@Override
	@Cacheable(value = "getAllBooks")
	public List<BooksModule> getAllCustomerBooks() {
	     List<BooksModule> allbooks = booksModuleRepo.findAll();
	     System.out.println("check the database how many Times get the Records");
	     return allbooks;
	}

	@Override
	@Cacheable(cacheNames = "booksmodule",key = "#id")
	public BooksModule getAllCustomerBooksById(Long id) {
		Optional<BooksModule> bookFindById = booksModuleRepo.findById(id);
		if(!bookFindById.isPresent()) {
			throw new BookIdNotFoundException("Book Id Not Found");

		}
		return bookFindById.get();
	}

}
