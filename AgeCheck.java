class AgeException extends Exception {
    AgeException(String message) {
        super(message);
    }
}
public class AgeCheck {

    static void checkAge(int age) throws AgeException {
        if (age < 18) {
            throw new AgeException("Age must be 18 or above"); // ✅ FIX
        } else {
            System.out.println("Eligible");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(16); // test value
        } 
        catch (AgeException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}