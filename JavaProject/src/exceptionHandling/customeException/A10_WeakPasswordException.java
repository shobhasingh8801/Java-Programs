package exceptionHandling.customeException;

public class A10_WeakPasswordException extends Throwable {
	private static final long serialVersionUID = 1L;
	@Override
	public String getMessage() {
		return "Password is weak";
	} 
}
