package exceptiondemo;

public class LowQuantityException extends RuntimeException
{
	public LowQuantityException(String message)     //please enter qty > 500
	{
		super(message);
	}
}
