//7. List Greeting: Create a list of 5 names. Use a loop to iterate through the list and print "Hello,
//[Name]!" for each.

import java.util.Arrays;
public class GreetingList{
  public static void main(String[] args){
  
  String Greeting[] = {"Segun", "Tunde", "Alfred", "Rasaq", "Lillith"};
  
  for (int index = 0; index < Greeting.length; index++){
  System.out.println("Hello" + " => " + Greeting[index]);
  }
  
  }

}
