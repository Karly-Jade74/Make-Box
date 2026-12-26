import java.util.Scanner;

public class Box {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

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
                if (row == 0 || row == height - 1 || col == 0 || col == width - 1) {
                    System.out.print(border);
                } else {
                    System.out.print(interior);
                }
            }
            System.out.println();
        }
        scanner.close();
    }
}
