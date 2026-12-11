// The finally block lets you execute code
// after try...catch, regardless of the result.

public class TryCatchFinally {
	public static void main(String[] args) {

		try {
			int[] myNumbers = {1, 2, 3};
			System.out.println(myNumbers[10]);

		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Something went wrong: " + e.getMessage());

		} finally {
			// always runs, with or without an exception
			System.out.println("The 'try catch' is finished.");
		}
	}
}
