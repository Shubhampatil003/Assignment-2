import java.util.Scanner;
	public class Qudrant{
	public static void main(String[] args){
	float x,y;
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter X-coordinate of Point A :");
	x=sc.nextFloat();
	System.out.println("Enter Y-coordinate of point A :");
	y=sc.nextFloat();
	
	System.out.println("Co-ordinates of point A are : " + "(" + x +"," + y +")");
	if(x>0 && y>0)
	System.out.println("Point A lies in 1st Quadrant !");

	else if(x<0 && y>0)
	System.out.println("Point A lies in 2nd Quadrant !");

	else if(x<0 && y<0)
	System.out.println("Point A lies in 3rd Quadrant !");

	else if(x>0 && y<0)
	System.out.println("Point A lies in 4th Quadrant !");

        else if(x==0 && y==0)
	System.out.println("Point A lies on Origin !");

    }
}