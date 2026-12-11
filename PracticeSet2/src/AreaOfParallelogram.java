import java.util.Scanner;

public class AreaOfParallelogram {
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);

    System.out.print("Enter base: ");
    int base = in.nextInt();

    System.out.print("Enter height: ");
    int height = in.nextInt();

    double area = base * height;
    System.out.println("Area of Parallelogram : " + area);
  }
}
