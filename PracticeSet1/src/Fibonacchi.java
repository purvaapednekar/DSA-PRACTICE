import java.util.Scanner;

public class Fibonacchi {
//  To calculate Fibonacci Series up to n numbers.
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number");
    int num = sc.nextInt();

    int a = 0;
    int b = 1;
    for (int i = 0; i < num; i++) {
      int c = a + b;
      a = b;
      b = c;
    }

    System.out.println("Your fibonacchi number is " + a);
  }
}
