package com.tca.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tca.entity.Book;
import com.tca.exception.BookAlreadyExistException;
import com.tca.exception.BookNotFoundException;
import com.tca.repository.BookRepository;

@Service("bookService")
public class BookServiceImpl implements BookService 
{
	@Autowired
	private BookRepository repo;

	@Override
	public Book saveBook(Book book) 
	{
		if( repo.existsById(book.getId()) )
		{
			throw new BookAlreadyExistException("Book with ID:"+ book.getId() +" is already Present !");
		}
		else
		{
			return repo.save(book);
		}
	}

	@Override
	public Book fetchBookById(Integer id) 
	{
		if( repo.existsById(id) )
		{
			return repo.findById(id).get();
		}
		else
		{
			throw new BookNotFoundException("Book with ID:"+ id + " is not Found !!");
		}
	}

	@Override
	public List<Book> fetchBooks() 
	{
		return repo.findAll();
	}

	@Override
	public void deleteBookId(Integer id) 
	{
		if( repo.existsById(id) )
		{
			repo.deleteById(id);
		}
		else
		{
			throw new BookNotFoundException("Book with ID:"+ id + " is not Found !!");
		}
	}

}
