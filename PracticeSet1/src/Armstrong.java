public class Armstrong {
  public static void main(String[] args) {
    //To find Armstrong Number between two given number.
    int start = 1;
    int end = 500;

    for (int i = start; i <= end ; i++) {
      int num = i;
      int temp = num;
      int sum = 0;

      while(temp > 0) {
        int rem = temp % 10;
        sum += (rem * rem * rem);
        temp /= 10;
      }

      if (sum == num) {
        System.out.println(num);
      }
    }
  }
}
