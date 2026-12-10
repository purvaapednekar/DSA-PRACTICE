import java.util.Scanner;

public class SimpleInterest {
  //Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter Principal : ");
    int p = input.nextInt();
    System.out.print("Enter ROI : ");
    int r = input.nextInt();
    System.out.print("Enter Time : ");
    int t = input.nextInt();

    int SI = (p * r * t) / 100;
    System.out.println(SI);

  }
}
