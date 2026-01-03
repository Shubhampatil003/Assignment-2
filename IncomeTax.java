import java.util.Scanner;
	public class IncomeTax{
	public static void main(String[] args){
	int basic;
	double tax=0;
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter the Basic Salary:");
	basic=sc.nextInt();
	
	if(basic<150000)
	{
	   tax=0;
	   System.out.println("Payable Income Tax is : " + tax);
        }

	else if(basic>150000 && basic<300000)
	{
	   tax=0.2 * basic;
	   System.out.println("Payable Income Tax is : " + tax);
	}

	else if(basic>300000)
	{
	   tax=0.3 * basic;
	   System.out.println("Payable Income Tax is : " + tax);
	}
      }
  }