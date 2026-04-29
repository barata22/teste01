import java.util.Scanner;
import java.util.Locale;

public class MyClass {
  public static void main(String args[]) {
      Locale.setDefault(Locale.US);
      Scanner sc = new Scanner(System.in);
      
      System.out.println("Hello GitHub!");
      
      sc.close();
  }
}