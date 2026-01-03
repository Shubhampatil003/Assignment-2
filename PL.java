import java.util.Scanner;
	public class PL{
	public static void main(String[] args){
	float CP,SP;
        double profit,loss;
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter Cost Price:");
	CP=sc.nextFloat();
         
        System.out.println("Enter Selling Price:");
        SP=sc.nextFloat();

        if(CP>SP)
        {
    	   loss=CP-SP;
           System.out.println("You have loss of Rs."+loss);
        }

        else 
       {
          profit=SP-CP;
          System.out.println("You have profit of Rs."+profit);
      }
    }
}