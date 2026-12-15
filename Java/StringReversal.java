//10. String Reversal: Take a word (e.g., "hello") and use a loop to build and print the reversed string ("olleh") without using built-in reverse functions.

public class StringReversal{
  public static void main(String[] args){
  
  String space = "";
  String word = "Hello";
  String reverse;
  
  for (int index =0; index < word.length(); index++){
  reverse = space;
  //reverse = word.charAt(index);
  System.out.print(reverse);
  }
  
  }

}
