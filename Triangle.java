import java.util.Scanner;
	public class Triangle{
	public static void main(String[] args){
	float a,b,c;
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter side 1:");
	a=sc.nextFloat();
	
	System.out.println("Enter side 2:");
	b=sc.nextFloat();
	
	System.out.println("Enter side 3:");
	c=sc.nextFloat();

       if(a+b>c && b+c>a && a+c>b)
       System.out.println("Valid Triangle!");
       else
       System.out.println("Not a valid Triangle!");
     }
  }