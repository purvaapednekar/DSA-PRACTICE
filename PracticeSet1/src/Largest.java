import java.util.Scanner;

public class Largest {
  //Take 2 numbers as input and print the largest number.
  public static void main(String[] args) {
//    Take 2 numbers as input and print the largest number.
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter num1 : ");
    int num1 = sc.nextInt();
    System.out.println("Enter num2 : ");
    int num2 = sc.nextInt();

    int max = 0;
    if(num1 > num2){
      max = num1;
    }else {
      max = num2;
    }

    System.out.println("Largest number is " + max);
  }
}
