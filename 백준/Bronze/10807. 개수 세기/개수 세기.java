import java.util.Scanner;

public class Main {
	public static void main(String args[])  {
		Scanner scan = new Scanner(System.in);
		
		int A = scan.nextInt();
		int[] B = new int[A];
		int D = 0;
		
		for(int i =0; i < A; i++) {
			B[i] = scan.nextInt();
		}
		
		int C = scan.nextInt();
		
		for(int j = 0; j < A; j++) {
			if(B[j] == C) {
				D++;
			}
		}
		System.out.println(D);
		
	}
}