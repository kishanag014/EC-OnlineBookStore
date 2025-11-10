package com.nareshit.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nareshit.entity.BooksModule;
import com.nareshit.model.ResponseMessage;
import com.nareshit.service.BooksService;
import com.nareshit.utility.Constants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Books Management", description = "APIs for managing books in the e-commerce bookstore")
public class BooksController {

	private static final Logger logger = LoggerFactory.getLogger(BooksController.class);
	@Autowired
	BooksService booksService;
	
	@Operation(
            summary = "Create a new book",
            description = "Registers a new book in the online bookstore",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Book details (title, name, author, etc.)",
                    required = true,
                    content = @Content(schema = @Schema(implementation = BooksModule.class))
            )
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Book saved successfully",
                    content = @Content(schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data",
                    content = @Content(schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = ResponseMessage.class)))
    })
	

	@PostMapping("/savebooks")
	public ResponseEntity<ResponseMessage> createBooks(@RequestBody BooksModule booksModule) {
		logger.info("📘Received request to save a new book: {}\", booksModule");
		
			if (booksModule.getName() == null || booksModule.getName().isEmpty() || 
				booksModule.getTitle() == null     || booksModule.getTitle().isEmpty()) {
				
				logger.warn("⚠️ Invalid input: book name/title is empty");
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
						HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "books name and title cannot be empty"));
			}
			BooksModule customerSaveBooks = booksService.customerSaveBooks(booksModule);
			if (customerSaveBooks != null) {
				logger.info("✅ Book saved successfully: {}", customerSaveBooks);
				
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS,
						"Customer  book saved successfully", customerSaveBooks));
			} else {
				logger.error("❌ Book save failed for input: {}", booksModule);
				
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
						"Customer books save failed", customerSaveBooks));
			}
		} 
	
    @Operation(summary = "Get all books", description = "Fetches the list of all available books")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Books retrieved successfully",
                    content = @Content(schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = ResponseMessage.class)))
    })
	
	@GetMapping("/getallbooks")
	public ResponseEntity<ResponseMessage> getAllBooks() {
    	  logger.info("📗 Fetching all books...");
			List<BooksModule> getAllCustomerBooks =  booksService.getAllCustomerBooks();
			
			if(getAllCustomerBooks!=null) {
				logger.info("✅ {} books retrieved successfully", getAllCustomerBooks.size());
				
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCCESS ,"Customer books fetched successfully",getAllCustomerBooks));
			}else {
				 logger.warn("⚠️ No books found in database");
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,Constants.FAILED,"No books found",getAllCustomerBooks));
			}
		} 
	
    @Operation(summary = "Get book by ID", description = "Fetches a book using its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Book retrieved successfully",
                    content = @Content(schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "404", description = "Book not found",
                    content = @Content(schema = @Schema(implementation = ResponseMessage.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = ResponseMessage.class)))
    })
    
	@GetMapping("/getallbyid/{id}")
	public ResponseEntity<ResponseMessage> getAllById(
			@Parameter(description = "ID of the book to be retrieved", required = true)
            @PathVariable Long id) {
    	    logger.info("📙 Fetching book with ID: {}", id);
			BooksModule getCustomerBooksById =  booksService.getAllCustomerBooksById(id);
			
			if(getCustomerBooksById!=null) {
				logger.info("✅ Book found with ID: {}", id);
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCCESS ,"Customer Book fetched successfully",getCustomerBooksById));
			}else {
				 logger.warn("⚠️ Book not found with ID: {}", id);
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,Constants.FAILED,"Book not found with ID:"+id,getCustomerBooksById));
			}
		}

}
