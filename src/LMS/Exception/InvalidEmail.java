package LMS.Exception;

public class InvalidEmail extends RuntimeException{
    public InvalidEmail(String message) {
        super(message);
    }
}
