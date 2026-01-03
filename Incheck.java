import java.util.Scanner;
	public class Incheck{
	public static void main(String[] args){
	int a,b,c;
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter 1st Number:");
	a=sc.nextInt();
        System.out.println("Enter 2nd Number:");
	b=sc.nextInt();
	System.out.println("Enter 3rd Number:");
	c=sc.nextInt();
        if(a>b && a<c)
        System.out.println("1st Number is Inbetween the other two numbers!");
        else 
        System.out.println("1st Number is not Inbetween the other two numbers!");

    }
}