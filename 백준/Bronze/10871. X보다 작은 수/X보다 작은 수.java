import java.util.Scanner;

public class Main {
	public static void main(String args[])  {
		Scanner scan = new Scanner(System.in);
		
		int A = scan.nextInt();
		int[] B = new int[A];
		int C = scan.nextInt();
		
		for(int i = 0; i < A; i++) {
			B[i] = scan.nextInt();
		}

		for(int j=0; j < A; j++) {
			if(C > B[j]){
				System.out.print(B[j]+" ");
			}
		}
	}	
}