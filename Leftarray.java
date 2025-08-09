package FileHandling;

public class Leftarray {
	public static void main(String[] args) {
		int[] arr = {2,1,4,3,5};
//		int n=arr.length;
		int[] left=new int[arr.length];
		
		left[0]=1;
  	for(int i=1;i<left.length;i++) {
		left[i]=arr[i-1]*left[i-1];
  		
  	  			
  		}

	}
}
