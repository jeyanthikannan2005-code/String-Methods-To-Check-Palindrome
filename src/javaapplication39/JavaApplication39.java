
package javaapplication39;
import java.util.Scanner;
public class JavaApplication39 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Sentence");
        String sent=sc.nextLine();
        String rev="";
        for(int i=sent.length()-1;i>=0;i--)
        {
            rev=rev+sent.charAt(i);
        }
        if(sent.equals(rev))
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not Palindrome");
        }
    }
    
}
