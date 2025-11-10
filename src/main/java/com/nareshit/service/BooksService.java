package com.nareshit.service;

import java.util.List;

import com.nareshit.entity.BooksModule;

public interface BooksService {

	BooksModule customerSaveBooks(BooksModule booksModule);

	List<BooksModule> getAllCustomerBooks();

	BooksModule getAllCustomerBooksById(Long id);

}
