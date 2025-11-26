package org.springboot.booklibrarymanagement.controller;

import java.util.List;
import java.util.Optional;

import org.springboot.booklibrarymanagement.entity.Books;
import org.springboot.booklibrarymanagement.entity.ResponseStructure;
import org.springboot.booklibrarymanagement.service.BooksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BooksController {
	
	@Autowired
	private BooksService booksService;
	
	@PostMapping(value = "/saveBooks")
	public ResponseEntity<ResponseStructure<Books>> addBooks(@RequestBody Books books) {
		return booksService.addBooks(books);
	}
	
	@GetMapping(value = "/getAllBooks")
	public ResponseEntity<ResponseStructure<List<Books>>> getAllBooks(){
		return booksService.getAllBooks();
	}
	
	@GetMapping(value = "/book/{id})")
	public ResponseEntity<ResponseStructure<Optional<Books>>> getBookById(@PathVariable int id) {
		return booksService.getBookById(id);
	}
	
	@PutMapping(value ="/book/{id}")
	public ResponseEntity<ResponseStructure<Books>> updateBooksByid(@RequestBody
			Books books, @PathVariable int id) {
		return booksService.updateBooksByid(books, id);
	}
	
	@DeleteMapping(value = "/delete/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteById(@PathVariable int id) {
		return booksService.deleteById(id);
	}
	

}
