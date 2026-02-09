class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}

class AgeCheck {   
    public static void validate(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age is less than 18.\n Access denied.");
        } else {
            System.out.println("Age is valid. Access granted.");
        }
    }
}

public class useredef {
    public static void main(String args[]) {
        try {
            AgeCheck.validate(16); 
        } catch (InvalidAgeException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }
}
