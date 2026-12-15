//Prime Generator: Use nested loops to find and print all prime numbers between 1 and 100.

public class PrimeGenerator{
  public static void main(String[] args){
  

  for (int number =1; number <=100; number++){
    int divisor =0;
    
    for (int count =1; count <=number; count++){
      if (number % count ==0){
          divisor++;
      }
    }
    if (divisor==2){
     System.out.println(number);
     }
  }

  
  
  }
}
