import java.util.Scanner;
	public class Positive{
	public static void main(String[] args){
	float num;
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter A Number:");
	num=sc.nextFloat();

        if(num>0)
        System.out.println("Number is Positive!");
        else 
        System.out.println("Number is Negative!");

    }
}