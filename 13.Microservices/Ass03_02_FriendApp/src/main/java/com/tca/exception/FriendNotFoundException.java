package com.tca.exception;

public class FriendNotFoundException extends RuntimeException {

	public FriendNotFoundException(String msg)
	{
		super(msg);
	}
}
