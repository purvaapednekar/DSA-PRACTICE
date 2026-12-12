import java.util.Scanner;

public class AreaOfEquilateralTriangle {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter side : ");
    int side =  sc.nextInt();

    double area = Math.sqrt(3) / 4 * (side * side);
    System.out.println("Area of equilateral triangle : " + area);
  }
}
