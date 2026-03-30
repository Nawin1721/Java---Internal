public class MultipleCatchDemo {
    public static void main(String[] args) {
        try {
            int[] arr = { 10, 20, 30 };
            int result = arr[2] / 0;
        } 
        catch (ArithmeticException e) {
            System.out.println("ArithmeticException Occured ");
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array is Out of Range ");
        }
        System.out.println("Program Finished");
    }
}