import java.util.Scanner;
public class Diamond {
  public static void main(String[] args) {
    Scanner keyboard = new Scanner (System.in);
    System.out.println("Please insert an Integer.");
    int rowSize = keyboard.nextInt();
    int colSize = rowSize;
    String[][] diamondArray = new String[rowSize][colSize];
    if(rowSize % 2 == 0){
      for(int rowIndex = rowSize; rowIndex<rowSize; rowIndex++){
        for(int colIndex = 0; colIndex<colSize; colIndex++){
            diamondArray[rowIndex][colIndex] = ("* ");
        }
        System.out.println();
      }
    }
    keyboard.close();
  }
}
