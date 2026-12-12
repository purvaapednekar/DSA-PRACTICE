import java.util.Scanner;

public class AreaOfRhombus {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter first diagonal : ");
    int d1 = sc.nextInt();

    System.out.print("Enter second diagonal : ");
    int d2 = sc.nextInt();

    double area = 0.5 * d1 * d2;

    System.out.println("Area of rhombus : " + area);



  }
}
