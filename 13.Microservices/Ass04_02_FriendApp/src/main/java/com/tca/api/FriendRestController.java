package com.tca.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tca.FriendAlreadyExitsException;
import com.tca.entity.FriendEntity;
import com.tca.exception.FriendNotFoundException;
import com.tca.service.FriendService;

@RestController
public class FriendRestController {

	
	@Autowired
	private FriendService friendService;
	
	@PostMapping("/friend/add")
	public ResponseEntity<FriendEntity> addFriendContact(@RequestBody FriendEntity friendEntity)
	{
		return new ResponseEntity<>(friendService.addFriend(friendEntity),HttpStatus.OK);
	}
	
	@GetMapping("friend/{phoneNumber}")
	public ResponseEntity<List<Object[]>> getFriendContacts(@PathVariable String phoneNumber)
	{
		return new ResponseEntity<>(friendService.fetchedAllFriend(phoneNumber),HttpStatus.OK);
	}
	
	@ExceptionHandler(FriendAlreadyExitsException.class)
	public ResponseEntity<String> handleFriendAlreadyExitsException(FriendAlreadyExitsException fr)
	{
		return new ResponseEntity<>(fr.getMessage(),HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(FriendNotFoundException.class)
	public ResponseEntity<String> handlerFriendNotFoundException(FriendNotFoundException fn)
	{
		return new ResponseEntity<>(fn.getMessage(),HttpStatus.BAD_REQUEST);
		
	}
	
}
