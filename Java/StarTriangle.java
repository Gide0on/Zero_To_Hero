//13. Star Triangle: Use a loop to print a right-angled triangle of stars (`*`) with 5 rows (Row 1: `*`,Row 2: `**`, etc.).

public class StarTriangle{
  public static void main(String[] args){
  
  int row = 9;
  for (int index=0; index < row; index++){
    for (int count =0; count < index; count++){
      System.out.print("*");
    }
    System.out.println();
  }
  
  }
}
