import java.util.Scanner;
	public class Divcheck{
	public static void main(String[] args){
	int num;
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter A Number:");
	num=sc.nextInt();

      //  if(num%5==0 && num%7==0)
      //  System.out.println("Number is Divisible by both 5 and 7");
      //  else 
      //  System.out.println("Number is Not Divisible by 5 and 7");

       if(num%5==0)
        {
	  if(num%7==0)
          System.out.println("Number is Divisible by both 5 and 7");
        }
        else 
        System.out.println("Number is Not Divisible by 5 and 7");



    }
}