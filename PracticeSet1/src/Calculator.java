import java.util.Scanner;

public class Calculator {
  public static void main(String[] args) {
//    Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter num1 : ");
    int num1 = sc.nextInt();
    System.out.println("Enter num2 : ");
    int num2 = sc.nextInt();
    System.out.println("Enter operator : ");
    char op = sc.next().charAt(0);

    int ans = 0;
    if (op == '+') {
      ans =  num1 + num2;
    }
    if (op == '-') {
      ans =  num1 - num2;
    }
    if (op == '*') {
      ans = num1 * num2;
    }
    if (op == '/') {
      ans = num1 / num2;
    }

    System.out.println("Ans is : " + ans);



  }
}
