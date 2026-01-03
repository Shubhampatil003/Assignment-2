import java.util.Scanner;
	public class Compare{
	public static void main(String[] args){
	float a,b;
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter 1st Number:");
	a=sc.nextFloat();
	
	System.out.println("Enter 2nd Number:");
	b=sc.nextFloat();
	

       if(a==b)
       System.out.println("Numbers are Equal!");
       else if(a>b)
       System.out.println("1st Number is Greater than 2nd! " + a);
       else if(a<b)
       System.out.println("2nd Number is Greater than 1st! " + b);


     }
  }