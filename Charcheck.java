import java.util.Scanner;
	public class Charcheck{
	public static void main(String[] args){
	char ch;
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter Alphabet:");
	ch=sc.next().charAt(0);
        if(ch>='a' && ch<='z')
        {
          if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
	  System.out.println("Alphabet is a Vowel!");
          else
          System.out.println("Alphabet is a Consonent!");
        }
       else
       {
         System.out.println("Enter lowercase Characters only!");
	 return;
       }


    }
}