package task.stream;

import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Stream {

  public static int addNumbers(int num1, int num2) {
    BinaryOperator<Integer> res = Integer::sum;
    return res.apply(num1, num2);
  }

  public static List<String> filterWordsByLetter(List<String> words, char letter) {
    Predicate<String> inLetter = (x) -> x.startsWith( Character.toString(letter));
    return words
            .stream()
            .filter(inLetter)
            .collect(Collectors.toList());
  }

  public static List<Integer> squareNumbers(List<Integer> numbers) {
    Function<Integer, Integer> numSqr = x -> (int) Math.pow((double) x, 2);
    return numbers
            .stream()
            .map(numSqr)
            .collect(Collectors.toList());
  }

  public static void printUpperCase(List<String> words) {
    Consumer<String> stUpper = s-> System.out.println(s.toUpperCase());
    words.forEach(stUpper);
  }

  public static int sumOfNumbers(List<Integer> numbers) {
    return numbers
            .stream()
            .mapToInt(Integer::intValue)
            .sum();
  }

  public static OptionalDouble averageOfNumbers(List<Integer> numbers) {
    return numbers
            .stream()
            .mapToInt(Integer::intValue)
            .average();
  }

  public static Optional<Integer> findMaxNumber(List<Integer> numbers) {
    return numbers
            .stream()
            .max(Integer::compareTo);
  }

  public static Optional<Integer> findMinNumber(List<Integer> numbers) {
    return numbers
            .stream()
            .min(Integer::compareTo);
  }

  public static boolean containsValue(List<Integer> numbers, int value) {
    Predicate<Integer> inList = x -> x.equals(value);
    return numbers
            .stream()
            .anyMatch(inList);
  }

  public static List<Integer> removeDuplicates(List<Integer> numbers) {
    return numbers
            .stream()
            .distinct()
            .collect(Collectors.toList());
  }

  public static List<Integer> stringLengths(List<String> words) {
    Function<String, Integer> stLen = String::length;
    return words
            .stream()
            .map(stLen)
            .collect(Collectors.toList());
  }

  public static String concatenateStrings(List<String> words) {
    return words
            .stream()
            .collect(Collectors.joining(" "));
  }

  public static List<Integer> filterEvenNumbers(List<Integer> numbers) {
    return numbers
            .stream()
            .filter(x -> x % 2 == 0)
            .collect(Collectors.toList());
  }

  public static Optional<Integer> findFirstEvenNumber(List<Integer> numbers) {
    return numbers
            .stream()
            .filter(x->x % 2 == 0)
            .findFirst();
  }

}