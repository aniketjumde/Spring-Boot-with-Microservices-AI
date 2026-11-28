package com.tca.exception;

public class EmployeeAlreadyExitsException  extends RuntimeException
{
	public EmployeeAlreadyExitsException(String msg)
	{
		super(msg);
	}

}
