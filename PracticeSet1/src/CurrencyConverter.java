import java.util.Scanner;

public class CurrencyConverter {
//  Input currency in rupees and output in USD.
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter rupees : ");
    int rupees = input.nextInt();

    double dollar = rupees / 92.55;
    System.out.println(dollar + "dollars");
  }
}
