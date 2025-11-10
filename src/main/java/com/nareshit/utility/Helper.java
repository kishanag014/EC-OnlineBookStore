package com.nareshit.utility;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;

import com.nareshit.entity.BooksExcelFile;

public class Helper {
	public static boolean checkExcelfile(MultipartFile file) {
		
		return file.getContentType().equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
	}
	
	
	public static List<BooksExcelFile> excelFilesInsertDaabase(InputStream io) throws IOException{
		
		//create empty list to store final book data 
		List<BooksExcelFile> list = new ArrayList<>();
		
		//use Set to store unique product names (avoid duplicates)
		Set<String> uniqeProduct = new HashSet<>();
		
		//Create workbook object from input stream 
		XSSFWorkbook work = new XSSFWorkbook(io);
		
		//Check if workbook has at least one sheet
		   if (work.getNumberOfSheets() == 0) {
		        work.close();
		        throw new IllegalArgumentException("Excel file has no sheets!");
		    }
		   
		//Get the first sheet form workbook(Sheet 0)
	   XSSFSheet sheetAt = work.getSheetAt(0);
	   
	   //create row iterator to loop through Excel rows
	   Iterator<Row> iteratorRows = sheetAt.iterator();
	   
	   //skip the header row(usually first row)
	   if(iteratorRows.hasNext()) {
		   iteratorRows.next();
	   }
		
	// Loop through remaining rows (actual data)
	   while(iteratorRows.hasNext()) {
		// Get the current row
		   Row iteratorRow = iteratorRows.next();
		   
		// Get all cells in this row
		   Iterator<Cell> cells = iteratorRow.iterator();
		   
		   // Create a new Book object to hold current row data
		   BooksExcelFile excelFile = new BooksExcelFile();
		   
		// Loop through each cell in the current row
		   while(cells.hasNext()) {
			   
			// Get current cell
			  Cell cell = cells.next();
			  
			// Decide based on column index
			  switch(cell.getColumnIndex()) {
			// Column 0: Product Name
			  case 0:
				  excelFile.setProductName(cell.getStringCellValue());
				  break;
				  
				// Column 1: Description
			  case 1:
				  excelFile.setDescription(cell.getStringCellValue());
				  break;
				  
				// Column 2: Price (numeric value)
			  case 2:
				  excelFile.setPrice(cell.getNumericCellValue());
				  break;
				  
				// For any other column: Do nothing
			   default:
				   break;
			  }
			  
			// Only add the book if the product name is unique
			  if(uniqeProduct.add(excelFile.getProductName())) {
				  list.add(excelFile);
			  }
			  
		   }
	   }
		// Return the final list of book objects
	   return list;
	   
	}

}
