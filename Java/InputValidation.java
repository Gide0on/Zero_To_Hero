//14. User Input Validation: Write a `while` loop that keeps asking the user to "Enter a positive number" until they actually enter a positive number.

import java.util.Scanner;
public class InputValidation{
  public static void main(String[] args){
  Scanner type = new Scanner(System.in);
  
  int number =0;
  while (number >=0){
  System.out.print("Enter a positive number: ");
  number= type.nextInt();

  }
  
  }
}
