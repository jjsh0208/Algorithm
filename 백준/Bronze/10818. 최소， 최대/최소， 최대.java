import java.util.Scanner;

public class Main {
	public static void main(String args[])  {
		Scanner scan = new Scanner(System.in);
		
		int A = scan.nextInt();
		int[] B = new int[A];
		
		for(int i = 0; i < A; i++) {
			B[i] = scan.nextInt();
		}
		int MAX = B[0];
		int MIN = B[0];
		for(int j = 1; j < A; j++) {
			if(B[j]> MAX) {
				MAX = B[j];
			}
			else if(B[j] < MIN) {
				MIN = B[j];
			}
		}
		System.out.println(MIN+" "+MAX);
		
	}
}	