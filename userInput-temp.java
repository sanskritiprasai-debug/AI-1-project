import java.util.Scanner;

/**
 * Write a description of class week2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class userInput
{
    
    public static void main (String[]arg)
    {
      
       Scanner sc=new Scanner(System.in);
       System.out.println("enter the firstNumber");
       int firstNumber=sc.nextInt();
       System.out.println("enter the secondNumber");
       int secondNumber=sc.nextInt();
       int result=firstNumber+secondNumber;
       System.out.println("the sum is"+result);
       
       
       
       
        
        
        
    }
}
