import java.util.Scanner;

public class PalindromeString {
//  To find out whether the given String is Palindrome or not
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String input = sc.next();

    String reverse = "";
    for (int i = input.length() - 1; i >= 0 ; i--) {
      reverse += input.charAt(i);
    }

    if (input.equals(reverse) ) {
      System.out.println("Palindrome");
    }else {
      System.out.println("Not Palindrome");
    }
  }
}
