import java.util.Scanner;
	public class Marks{
	public static void main(String[] args){
	int M1,M2,M3;
	
	float total=0,avg=0,per=0;
	
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the marks of Maths : ");
	M1=sc.nextInt();

	System.out.println("Enter the marks of Science : ");
	M2=sc.nextInt();

	System.out.println("Enter the marks of History : ");
	M3=sc.nextInt();

	total=M1+M2+M3;
 	System.out.println("Total Marks Obtained : " + total);

        per=(total*100)/300;
        System.out.println("Percentage Earned : " + per + "%");

	avg=total/3;
	System.out.println("Average Marks Secured : " + avg);


	if(per>80)
	System.out.println("1st Class ! ");
	
	else if(per<80 && per >60)
	System.out.println("2nd Class ! ");

	else if(per<60 && per>40)
	System.out.println("Pass Class ! ");
         
	else
	System.out.println("Failed ! ");

     }
}











