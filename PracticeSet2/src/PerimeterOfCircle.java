import java.util.Scanner;

public class PerimeterOfCircle {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter radius : ");
    int r = sc.nextInt();

    double area = 2 * 3.14 * r * r;
    System.out.println("Perimeter of circle is  : " + area);
  }
}
