import java.util.Scanner;
	public class TimeCheck{
	public static void main(String[] args){
         int hr,min,sec;
	 Scanner sc=new Scanner(System.in);
	
	 System.out.println("Enter The Time In Following Format!");

	 System.out.println("\nHours:");
	 hr=sc.nextInt();
         
	 System.out.println("Minutes:");
	 min=sc.nextInt();
 	
	 System.out.println("Seconds:");
	 sec=sc.nextInt();

	 if((0<=hr&& hr<24) && (0<=min && min<60) && (0<=sec && sec<60))
	 {

         System.out.println("Time is Valid!");
         System.out.println("\nActual Time is: " + hr + ":" + min + ":" + sec +" ");
         }
         else
	 System.out.println("Invalid Time!");
     }
  }  
