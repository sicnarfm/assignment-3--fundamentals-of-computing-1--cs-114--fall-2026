import java.util.Scanner;
public class Diamond {
  public static void main(String[] args) {
    Scanner keyboard = new Scanner (System.in);
    System.out.println("Please insert an Integer.");
    int rowSize = keyboard.nextInt();
    int colSize = rowSize;
    int[][] diamondArray = new int[rowSize][colSize];
    if(rowSize % 2 == 0){
      for(int row = 0; row<rowSize; row++){
        for(int col = 0; col<colSize; col++){
          System.out.println("* ");
        }
      }
    }

  }
}
