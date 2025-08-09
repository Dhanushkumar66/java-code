package number;
import java.util.Scanner;
public class neon {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("enter a number:");
		int num=s.nextInt();
		int sq=num*num;
		int rem,sum=0;
		while(sq>0) {
			rem=sq%10;
			sum+=rem;
			sq/=10;
			
		}
		if(num==sum) {
			System.out.println("its neon");
			
			
		}
		else {
			System.out.println("not a neon");
		}
	
		
		

	}

}
