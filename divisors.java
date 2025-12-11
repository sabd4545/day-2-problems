public class Divisors {
	public static void main(String[] args) {
		int n = 30;
		if (args.length > 0) {
			try {
				n = Integer.parseInt(args[0]);
			} catch (NumberFormatException e) {
				System.out.println("Invalid number provided; using default 30.");
			}
		}

		System.out.println("Divisors of " + n + ":");
		for (int d = 1; d <= n; d++) {
			if (n % d == 0) {
				System.out.println(d);
			}
		}
	}

}
