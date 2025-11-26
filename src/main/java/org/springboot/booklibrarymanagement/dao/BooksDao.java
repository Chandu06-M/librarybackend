package org.springboot.booklibrarymanagement.dao;

import java.util.List;
import java.util.Optional;

import org.springboot.booklibrarymanagement.entity.Books;
import org.springboot.booklibrarymanagement.repository.BooksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


@Repository
public class BooksDao {
		
	@Autowired
	private BooksRepository booksRepository;
	
//Add Book
	public Books addBooks(Books books) {
		return booksRepository.save(books);
	}
	
// get All Books
	public List<Books> getAllBooks() {
		return booksRepository.findAll();
	}
// get Book By Id
	public Optional<Books> getBookById(int id) {
		return booksRepository.findById(id);
	}
// Update Book by id
	public Books updateBookById(Books books) {
		return booksRepository.save(books);
	}
// Delete Book by id
	public boolean deleteById(int id) {
		Optional<Books> recBook = getBookById(id);
		if(recBook.isPresent()) {
			booksRepository.delete(recBook.get());
			return true;
		}
		return false;
	}

}
