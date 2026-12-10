import java.util.Scanner;
public class For_loop{
    public static void main(String[] args) {
        Scanner type = new Scanner(System.in);

        int Rows;
        int Columns;
        char Symbols;

        System.out.print("Enter Number Rows: ");
        Rows = type.nextInt();

        System.out.print("Enter Number of Columns: ");
        Columns = type.nextInt();

        System.out.print("Enter a symbol You want to display: ");
        Symbols = type.next().charAt(0);

            
        
            for (int Rcounter = 1; Rcounter <= Rows; Rcounter++){

                for (int Ccounter = 1; Ccounter <= Rcounter; Ccounter++){
                    System.out.print(Symbols);
                }
            System.out.println();
            }
            
        
    }
}