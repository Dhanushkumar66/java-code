package FileHandling;

public class Mythreat {
	public static void main(String[] args) {
		int start = 1;
		int end =100;
		Thread[] arr = new Thread[end-start+1];
		int k=0;
		for(int i=start;i<=end;i++) {
			arr[k]=new Prime(i);
			k++;
		}
		for(Thread i :arr) {
			i.start();
		}
		}
		
		
	}


