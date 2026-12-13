import java.util.Scanner;

public class PerimeterOfEquilateralTriangle {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter side = ");
    int side = sc.nextInt();

    double perimeter = 3 * side;
    System.out.println("Perimeter Of Equilateral Triangle : " + perimeter);
  }
}
