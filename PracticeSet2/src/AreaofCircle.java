import java.util.Scanner;

public class AreaofCircle {
  public static void main(String[] args) {
    //Area Of Circle Java Program
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter radius : ");
    int radius = sc.nextInt();

    double circle = 3.14 * radius * radius;
    System.out.println("Area of circle is : " + circle);
  }
}
