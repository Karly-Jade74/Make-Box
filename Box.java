import java.util.Scanner;

public class Box {

    public static void main(String[] args) {
        // Create a Scanner object to collect user input
        Scanner scanner = new Scanner(System.in);

        // Collect inputs in the specified order
        System.out.print("Enter width    : ");
        int width = scanner.nextInt();

        System.out.print("Enter height   : ");
        int height = scanner.nextInt();

        System.out.print("Enter interior : ");
        char interior = scanner.next().charAt(0);

        System.out.print("Enter border   : ");
        char border = scanner.next().charAt(0);

        // Print the box
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                // Print border if it's a border position
                if (row == 0 || row == height - 1 || col == 0 || col == width - 1) {
                    System.out.print(border);
                } else {
                    // Otherwise, print interior character
                    System.out.print(interior);
                }
            }
            // Move to the next line after printing a row
            System.out.println();
        }

        // Close the scanner
        scanner.close();
    }
}
