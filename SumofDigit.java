public class SumofDigit {
	public static void main(String[] args) {
		int n;
		if (args.length > 0) {
			try {
				n = Integer.parseInt(args[0]);
			} catch (NumberFormatException e) {
				System.out.println("Invalid argument; falling back to interactive input.");
				n = readFromStdin();
			}
		} else {
			n = readFromStdin();
		}

		int sum = 0;
		int temp = Math.abs(n);
		while (temp != 0) {
			sum += temp % 10;
			temp /= 10;
		}

		System.out.println("Sum of digits: " + sum);
	}

	private static int readFromStdin() {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.print("Enter an integer: ");
		while (!sc.hasNextInt()) {
			System.out.print("Please enter a valid integer: ");
			sc.next();
		}
		int val = sc.nextInt();
		sc.close();
		return val;
	}
}


