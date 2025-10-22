import java.util.*;

public class Binary{
	public static void main (String arg[]){
		Scanner sc = new Scanner (System.in);
		System.out.print("Kaalagan san jaz:");
		int number = sc.nextInt();

		String binary = Integer.toBinaryString(number);
	    System.out.println("binarnyi kod" + binary);		

	}	

	
}