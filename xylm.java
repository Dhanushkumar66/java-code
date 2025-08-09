package number;
import java.util.Scanner;
public class xylm {

	public static void main(String[] args) {
		Scanner s =new Scanner(System.in);
		System.out.println("enter a no");
		int num=s.nextInt();
		int num1=s.nextInt();
		int num2=s.nextInt();
		int sum1=0,sum2=0,rem;
			rem=num%10;
			sum1+=rem;
			num/=10;
			while(num>9) {
				rem=num%10;
				sum2+=rem;
				num/=10;
				
			}
			sum1+=num;
			if(sum1==sum2) {
				System.out.println("xylm");
				
			}
			else
				System.out.println("pholem");
	}

}
