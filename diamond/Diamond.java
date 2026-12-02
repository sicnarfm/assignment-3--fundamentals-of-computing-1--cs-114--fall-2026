import java.util.Scanner;
public class Diamond {
  public static void main(String[] args) {
    Scanner keyboard = new Scanner (System.in);
    System.out.println("Please insert an Integer.");
    int rowLength = keyboard.nextInt();
    int colLength = rowLength;
    String[][] diamondArray = new String[rowLength][colLength];
    if(rowLength % 2 == 0){
      for(int rowIndex = rowLength-1; rowIndex>-1; rowIndex--){
        for(int colIndex = 0; colIndex<colLength; colIndex++){
          diamondArray[rowIndex][colIndex] = ("* ");
          System.out.print(diamondArray[rowIndex][colIndex]);
        }
        System.out.println();
      }
    }
    keyboard.close();
  }
}
