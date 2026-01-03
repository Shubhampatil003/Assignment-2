import java.util.Scanner;
	public class Maxmin{
	public static void main(String[] args){
	float a,b,c;
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter 1st Number:");
	a=sc.nextFloat();
	
	System.out.println("Enter 2nd Number:");
	b=sc.nextFloat();
	
	System.out.println("Enter 3rd Number:");
	c=sc.nextFloat();

       if(a>b && a>c )
       System.out.println("Maximum Number is: " + a);
       else if(b>a && b>c)
       System.out.println("Maximum Number is: " + b);	
       else if(c>a && c>b)
       System.out.println("Maximum Number is: " + c);


     }
  }
**