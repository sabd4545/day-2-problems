import java.util.Scanner;

public class tables {
	public static void main(String[] args) {
		int n = 0;
		int upto = 10;

		if (args.length >= 1) {
			try {
				n = Integer.parseInt(args[0]);
			} catch (NumberFormatException e) {
				System.out.println("Invalid first argument; expecting an integer.");
				return;
			}
			if (args.length >= 2) {
				try {
					upto = Integer.parseInt(args[1]);
				} catch (NumberFormatException e) {
					System.out.println("Invalid second argument; expecting an integer. Using default 10.");
				}
			}
		} else {
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter number to print table for: ");
			if (sc.hasNextInt()) {
				n = sc.nextInt();
			} else {
				System.out.println("Invalid input; exiting.");
				sc.close();
				return;
			}
			System.out.print("Enter length of table (default 10): ");
			if (sc.hasNextInt()) {
				upto = sc.nextInt();
			}
			sc.close();
		}

		System.out.println("Multiplication table for " + n + " up to " + upto + ":");
		for (int i = 1; i <= upto; i++) {
			System.out.println(n + " x " + i + " = " + (n * i));
		}
	}
}


