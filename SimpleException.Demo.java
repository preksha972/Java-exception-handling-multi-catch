import java.util.Scanner;

public class SimpleExceptionDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Read array size
            System.out.print("Enter number of elements: ");
            int n = scanner.nextInt();

            int[] numbers = new int[n];

            // Read array elements
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                numbers[i] = scanner.nextInt();
            }

            // Find smallest element
            int min = numbers[0];
            for (int i = 1; i < n; i++) {
                if (numbers[i] < min) {
                    min = numbers[i];
                }
            }

            // Divide each element by the smallest element
            System.out.println("\nDividing each element by the smallest element (" + min + "):");
            for (int i = 0; i < n; i++) {
                try {
                    int result = numbers[i] / min;
                    System.out.println(numbers[i] + " / " + min + " = " + result);
                } catch (ArithmeticException e) {
                    System.out.println("Cannot divide by zero!");
                }
            }

            // Access element by index
            System.out.print("\nEnter index to access an element: ");
            int index = scanner.nextInt();
            try {
                System.out.println("Element at index " + index + " is: " + numbers[index]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid index! Index is out of bounds.");
            }

        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Program finished.");
        }
    }
}
