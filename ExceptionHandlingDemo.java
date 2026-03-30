public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int result = a / b;
        } catch (ArithmeticException e) {
            System.out.println("Exception caught : Division By zero is not allowed");
        } finally {
            System.out.println("Finally Block always Executes");
        }
        System.out.println("Program Continues>>>");
    }
}