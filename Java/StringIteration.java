//4. String Iteration: Take the string "PROGRAMMING" and use a loop to print each letter on a new line.

public class StringIteration{
  public static void main(String[] args){
  
  String  word = "PROGRAMMING";
  for (int index =0; index < word.length(); index++){
    System.out.println(word.charAt(index));
  }
  
  }


}
