//custom exception (unchecked exception)
package exceptionhandling;

public class VoteNotEligibleException extends RuntimeException {
	private String message="Only Age of 18 above are elible for Vote";
	
	VoteNotEligibleException(String message)
	{
		this.message=message;
	}
	
	@Override
	public String getMessage() {
		return message;
	}
}

