import java.util.Scanner;
public class Diamond {
  public static void main(String[] args) {
    Scanner keyboard = new Scanner (System.in);
    System.out.println("Please insert an Integer.");
    int size = keyboard.nextInt();
    String[][] diamondArray = new String[size][size];
    if(size % 2 == 0){
      for(int rowIndex = size-1; rowIndex>-1; rowIndex--){
        for(int colIndex = 0; colIndex<size; colIndex++){
          diamondArray[rowIndex][colIndex] = ("* ");
          System.out.print(diamondArray[rowIndex][colIndex]);
        }
        System.out.println();
      }
    }
    keyboard.close();
  }
}
