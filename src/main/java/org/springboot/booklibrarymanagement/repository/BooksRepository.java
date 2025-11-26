package org.springboot.booklibrarymanagement.repository;

import org.springboot.booklibrarymanagement.entity.Books;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BooksRepository extends JpaRepository<Books, Integer>{
	
}
