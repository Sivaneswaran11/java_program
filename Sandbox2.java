import java.util.Scanner;
class Sandbox2 {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = scan.nextInt();

        if (n < 3) {
            System.out.println("Please enter a number greater than 2.");
            return;
        }

        System.out.println("*".repeat(n)); // First line

        // Top section (from i = 0 to n/2 - 1)
        for (int i = 0; i < n / 2 - 1; i++) {
            System.out.println(" ".repeat(i + 1) + "*".repeat(n - 2 - 2 * i));
        }

        // Middle section (this will be the part in the middle for odd or even n)
        if (n % 2 != 0) {
            System.out.println(" ".repeat(n / 2) + "*");
        }

        // Bottom section (this goes from j = 0 to n/2 - 1)
        for (int j = 0; j < n / 2 - 1; j++) {
            System.out.println(" ".repeat(n / 2 - 2 - j) + "*".repeat(j + 1) + "*".repeat(j));
        }

        // Last line
        System.out.println("*".repeat(n));
    }
}
