package lab5;

public class exercise5 {
	public static long factorialProcedural(int n) {
		long result = 1L;
		for (int i = 1; i <= n; i++) {
			result *= i;
		}
		return result;
	}
	public static long factorialRecursive(int n) {
		if (n <= 1) {
			return 1L;
		}
		return n * factorialRecursive(n - 1);
	}
	public static void main(String[] args) {
		int[] inputs = {3, 6, 10, 50};
		
		System.out.println("Input Procedural Recursive");
		System.out.println("--------------------------------");
		
		for (int n : inputs) {
			System.out.println(n + "\t" + factorialProcedural(n) + "\t\t" + factorialRecursive(n));
		}
	}
}