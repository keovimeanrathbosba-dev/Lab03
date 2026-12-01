package lab5;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class exercise9 {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(5, 2, 9, -1, 3, -8, 20, -50);
		
		System.out.println("a) Cubes of each number: ");
		numbers.stream()
		.map(n -> n * n * n)
		.forEach(cube -> System.out.print(cube + " "));
		System.out.println("\n");
		
		System.out.println("b) Positive numbers: ");
		numbers.stream()
		.filter(n -> n > 0)
		.forEach(pos -> System.out.print(pos + " "));
		System.out.println();
		
		List<Integer> sortedNumbers = numbers.stream();
		.sorted()
		.collect(Collectors.toList());
		System.out.println("c) Sorted List: " + sortedNumbers);
	}
}