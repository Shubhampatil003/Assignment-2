import java.util.Scanner;
	public class LibFine{
	public static void main(String[] args){
	int n,id;
	int fine=0;
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter Book ID : ");
	id=sc.nextInt();
	
	System.out.println("Enter the Number of Late days for submission : ");
	n=sc.nextInt();
	if(n<5)
	fine=10;
	else if(n>6 && n<10)
	fine=20;
	else if(n>10)
	fine=50;
	
	System.out.println("Fine Charged is : " + fine + "Rs" );
	}
}