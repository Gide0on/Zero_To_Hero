//6. Multiplication Table: Ask the user for a number (e.g., 5). Use a loop to print its multiplication
//table from 1 to 10 (e.g., "5 x 1 = 5").

import java.util.Scanner;
public class MultiplicationTable{
  public static void main(String[] args){
  Scanner type = new Scanner(System.in);
  
System.out.print("Enter a number: ");
int Number = type.nextInt();


for (int count =1; count <=10; count++){
System.out.println(Number + "x" + count + "=" + Number*count);

}

  }
}
