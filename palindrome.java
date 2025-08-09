package number;
import java.util.Scanner;
public class palindrome {

	public static void main(String[] args) {
		
		
		Scanner s = new Scanner(System.in);
		System.out.println("enter a number");
		int num=s.nextInt();
		int rem,rev=0,temp=num;
		while(num>0) {
			rem=num%10;
			rev=rev*10+rem;
			num/=10;
			
		}
		if(rev==temp) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not a palindrome");
		}
		
		
	}

}


