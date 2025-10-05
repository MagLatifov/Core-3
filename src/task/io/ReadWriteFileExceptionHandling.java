package task.io;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Scanner;

public class ReadWriteFileExceptionHandling {

  public static void createAndWriteFile(String fileName, String content) {
    try (FileOutputStream fs = new FileOutputStream(fileName, false)) {
      byte[] buf = content.getBytes();
      fs.write(buf, 0, buf.length);
    } catch (IOException e) {
      System.out.println(e.getMessage());
    }
  }

  public static void createFileFromConsoleInput() {
    Scanner sc = new Scanner(System.in);
    String fName = sc.nextLine().trim();
    String contentFile = sc.nextLine();
    try (FileOutputStream fOut = new FileOutputStream(fName, false)) {
      byte[] buf = contentFile.getBytes();
      fOut.write(buf, 0, buf.length);
    } catch (IOException ex) {
      System.out.println(ex.getMessage());
    }
  }

  public static double divideNumbers(double a, double b) {
    if (b == 0)
      throw new ArithmeticException("На ноль делить нельзя");
    return a / b;
  }

  public static void readNumberAndPrintSquare() {
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    System.out.println(Math.pow((double) num, 2 ));
  }

  public static void readFileAndPrint(String fileName) {
    try (BufferedReader fInput = new BufferedReader(new FileReader(fileName))) {
      String lines = "";
      while ((lines = fInput.readLine()) != null) {
        System.out.println(lines);
      }
    } catch (IOException e) {
      System.out.println(e.getMessage());
    }
  }

  public static int convertStringToNumber(String str) {
    return Integer.parseInt(str);
  }

  public static void divideConsoleInput() {
    Scanner sc = new Scanner(System.in);
    int numOne = sc.nextInt();
    int numTwo = sc.nextInt();
    if (numTwo == 0) throw new ArithmeticException("На ноль делить нельзя.");
    double delCh = (double) numOne / numTwo;
    System.out.println(delCh);
  }

  public static void createFileAndReadFirstWord(String fileName, String content) {
    try {
      Files.write(
              Paths.get(fileName),
              content.getBytes(),
              StandardOpenOption.CREATE,
              StandardOpenOption.TRUNCATE_EXISTING
      );

      List<String> strLines = Files.readAllLines(Paths.get(fileName));
      String firstLine = strLines.getFirst();

      String[] words = firstLine.split("\\s+");
      System.out.println(words[0]);

    } catch (IOException ex) {
      System.out.println(ex.getMessage());
    }
  }


  public static void main(String[] args) {
    createFileFromConsoleInput();
    readNumberAndPrintSquare();
    divideConsoleInput();
    createFileAndReadFirstWord("test.txt", "Hello world");
  }
}