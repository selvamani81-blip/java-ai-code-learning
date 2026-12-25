package com.example.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TestCode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 3, 2, 1, 5, 6, 4 };

		Integer output = Arrays.stream(arr).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst()
				.get();
		System.out.println(output);

		int[] arr1 = { 3, 2, 1, 5, 6, 4, 5, 3 };

		Set<Integer> values = new HashSet<>();

		List<Integer> duplicate = Arrays.stream(arr1).boxed().filter(num -> !values.add(num))
				.collect(Collectors.toList());

		System.out.println(duplicate);

		String str1 = "listen";
		String str2 = "silent";

		char[] strArr1 = str1.toCharArray();
		char[] strArr2 = str2.toCharArray();

		Arrays.sort(strArr1);
		Arrays.sort(strArr2);

		System.out.println(Arrays.equals(strArr1, strArr1));

		int[] arr3 = { 4, 2, 1, 6 };

		Set<Integer> arrayValues = new HashSet<>();

		for (int num : arr3) {
			arrayValues.add(num);
		}

		List<Integer> missingNumbers = IntStream.range(1, 6).filter(num -> !arrayValues.contains(num)).boxed()
				.collect(Collectors.toList());

		System.out.println(missingNumbers);

		int[] arr4 = { 4, 2, 1, 6, 5, 0 };

		Set<Integer> numbers = new HashSet<>();

		for (int index = 0; index < arr4.length; index++) {
			numbers.add(arr4[index]);
		}

		List<List<Integer>> numPair = new ArrayList<>();

		for (int i = 0; i < arr4.length; i++) {

			for (int j = i + 1; j < arr4.length; j++) {
				int sum = arr4[i] + arr4[j];
				if (numbers.contains(sum)) {
					List<Integer> pair = new ArrayList<>();
					pair.add(arr4[i]);
					pair.add(arr4[j]);
					numPair.add(pair);
				}

			}
		}
		
		System.out.println(numPair);
		
		


		List<String> collections = new ArrayList<>();
		collections.add("Java");

		// getFormattedString("Java");

		List<String> words = Arrays.asList("boil", "cat", "apple", "dog", "doOrDie", "ant", "ball", "doll", "doctor");

		words.stream().sorted().forEach(System.out::println);

		List<Character> result = words.stream().flatMap(word -> word.chars().mapToObj(c -> (char) c))
				.collect(Collectors.toList());

		System.out.println(result);

		Set<Character> set = new HashSet<>();

		// Count occurrences of characters in 'words'
		Map<Character, Long> charCount = words.stream().flatMap(word -> word.chars().mapToObj(c -> (char) c))
				.filter(c -> c == 'a' || c == 'b' || c == 'c' || c == 'd') // Keep only 'a', 'b', 'c', 'd'
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())); // Count occurrences

		// Sort and print the result
		charCount.entrySet().stream().sorted(Map.Entry.comparingByKey()) // Sort by character
				.forEach(entry -> System.out.println(entry.getKey() + "-" + entry.getValue()));

		// Output such like below sorted characters and with their count
		// a-2
		// b-2
		// c-1
		// d-4
	
	}

}