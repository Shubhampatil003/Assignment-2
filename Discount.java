import java.util.Scanner;
	public class Discount{
	public static void main(String[] args){
	int I1,I2,I3;
        int p1=55,p2=45,p3=28;

        double total=0,dis=0,amt=0;
	
	Scanner sc=new Scanner(System.in);
        
        System.out.println("Menu:");
	System.out.println("\nPrice of 1kg Rice is 55 Rs.");
        System.out.println("\nPrice of 1kg Sugar is 45 Rs.");
        System.out.println("\nPrice of 1kg Potatoes is 28 Rs.");

	System.out.println("\nEnter the Quantity of Rice in Kgs : ");
	I1=sc.nextInt();

	System.out.println("Enter the Quantity of Sugar in Kgs : ");
	I2=sc.nextInt();

	System.out.println("Enter the Quantity of Potatoes in Kgs : ");
	I3=sc.nextInt();

	total=(I1*p1 + I2*p2 + I3*p3);
 	System.out.println("Total payable amount is : " + total + "Rs");

	if(total>3000)
	{
	   dis=0.2*total;
	}
	else if(total<3000 && total >1500)
	{
	   dis=0.15*total;
        }

	else if(total<1500 && total>900)
	{
           dis=0.08*total;

        }

        else
	{
	   System.out.println("Sorry We Don't have any Discount For You !");
	   

        }

           amt=total-dis;
	   System.out.println("Discount Applicable : " + dis + "Rs");
           System.out.println("Payable Amount After Discount is:" + amt + "Rs");
         
     }
}











