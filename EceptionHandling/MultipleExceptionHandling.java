
public class MultipleExceptionHandling {

    public static void main(String[] args) {

        try {
            int arr[] = {10, 20, 30};

            System.out.println(arr[5]);

            int result = 10 / 0;
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid Array Index!");
        }

        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        }

        finally {
            System.out.println("Finally block executed.");
        }
    }
}
