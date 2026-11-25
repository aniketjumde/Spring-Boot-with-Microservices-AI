package com.tca.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tca.entity.Book;
import com.tca.exception.BookAlreadyExistException;
import com.tca.exception.BookNotFoundException;
import com.tca.service.BookService;
import com.tca.util.JwtUtil;

@RestController
public class BookRestController 
{
	@Autowired
	private BookService service;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	
	@PostMapping("/login")
	public ResponseEntity<JwtResponse> login(@RequestBody AuthRequest authRequest)
	{
		
		Authentication authentication=authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())		
				
				);

		String token=jwtUtil.generateToken(authRequest.getUsername());
		JwtResponse jwtResponse = new JwtResponse(authRequest.getUsername(), token);  // username, token
		return new ResponseEntity<JwtResponse>(jwtResponse,HttpStatus.OK);
		
	}
	
	
	
	
	
	@GetMapping(
				value="/{id}", 
				produces= MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Book> getBookById(@PathVariable Integer id)
	{
		Book book = service.fetchBookById(id);
		return new ResponseEntity<Book>(book, HttpStatus.OK);
	}
	
	@GetMapping(value="/books", produces=MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Book>> getBooks()
	{
		//List<Book> books = service.fetchBooks();
		//return new ResponseEntity<List<Book>>( books, HttpStatus.OK);
		
		return new ResponseEntity<List<Book>>(service.fetchBooks(), HttpStatus.OK);
	}
	
	
	@PostMapping(value="/create",
				consumes=MediaType.APPLICATION_JSON_VALUE,
				produces=MediaType.APPLICATION_JSON_VALUE)
	
	public ResponseEntity<Book> savebook(@RequestBody Book book)
	{
		//Book updatedBook = service.saveBook(book);
		//return new ResponseEntity<Book>(book, HttpStatus.OK);
			
		return new ResponseEntity<Book>( service.saveBook(book) , HttpStatus.OK);
	}
	
	@DeleteMapping(value="/{id}")
	public ResponseEntity<Void> deleteBook(@PathVariable Integer id)
	{
		service.deleteBookId(id);
		return new ResponseEntity<Void>( HttpStatus.OK);
	}
	
	
	/* Local Exception handler */
	
	@ExceptionHandler(BookNotFoundException.class)
	public ResponseEntity<String> handleBookNotFoundException(BookNotFoundException ex)
	{
		return new ResponseEntity<String>("Error :" + ex.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(BookAlreadyExistException.class)
	public ResponseEntity<String> handleBookAlreadyExist(BookAlreadyExistException ex) 
	{
		return new ResponseEntity<String>(ex.getMessage(), HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleException(Exception ex) 
	{
		return new ResponseEntity<String>(ex.getMessage(), HttpStatus.BAD_REQUEST);
	}
}








