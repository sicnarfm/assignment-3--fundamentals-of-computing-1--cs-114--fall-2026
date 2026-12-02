import java.util.Scanner;
public class Diamond {
  public static void main(String[] args) {
    Scanner keyboard = new Scanner (System.in);
    System.out.println("Please insert an Integer.");
    int size = keyboard.nextInt();
    boolean even = (size % 2 == 0);
    String[][] diamondArray = new String[size][size];
    for(int rowIndex = 1; rowIndex>-1; rowIndex--){
      for (int spaces = 0; spaces < size - rowIndex; spaces++) {
        System.out.print(" ");
      }
      for(int asterisks = 0; asterisks<=rowIndex; asterisks++){
        diamondArray[rowIndex][asterisks] = ("* ");
        System.out.print(diamondArray[rowIndex][asterisks]);
      }
        System.out.println();
    }
    keyboard.close();
  }
}
