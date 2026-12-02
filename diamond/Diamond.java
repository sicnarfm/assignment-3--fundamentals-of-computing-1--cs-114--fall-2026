import java.util.Scanner;
public class Diamond {
  public static void main(String[] args) {
    Scanner keyboard = new Scanner (System.in);
    System.out.println("Please insert an Integer.");
    int rowLength = keyboard.nextInt();
    int colSize = rowLength;
    String[][] diamondArray = new String[rowLength][colSize];
    if(rowLength % 2 == 0){
      for(int rowIndex = rowLength; rowIndex<rowLength; rowIndex++){
        for(int colIndex = 0; colIndex<colSize; colIndex++){
            diamondArray[rowIndex][colIndex] = ("* ");
        }
        System.out.println();
      }
    }
    keyboard.close();
  }
}
