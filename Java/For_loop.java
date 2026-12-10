import java.util.Scanner;
public class For_loop{
    public static void main(String[] args) {
        Scanner type = new Scanner(System.in);

        int Rows;
        int Columns;
        char Symbols;
        // i declared the variables i want to use here.

        System.out.print("Enter Number Rows: ");
        Rows = type.nextInt(); // i collect the number of rows from the user.

        System.out.print("Enter Number of Columns: ");
        Columns = type.nextInt(); // i collect the number of columns from the user.

        System.out.print("Enter a symbol You want to display: ");
        Symbols = type.next().charAt(0); // i collect the symbol/character of choice the user would like from the user. 

            
        
            for (int Rcounter = 1; Rcounter <= Rows; Rcounter++){// i use a for loop to iterate through the number of rows the user has inputted.
                // here the result of the for loop is that it will print the number of rows the user has inputted.

                for (int Ccounter = 1; Ccounter <= Rcounter; Ccounter++){// i use a nested for loop to iterate through the number of columns the user has inputted.
                    //here the counter will print the number of columns the user has inputted.

                    System.out.print(Symbols);// i print the symbol/character the user has inputted.
                }
            System.out.println();// i print a new line after each row is printed.
            }
            
        
    }
}