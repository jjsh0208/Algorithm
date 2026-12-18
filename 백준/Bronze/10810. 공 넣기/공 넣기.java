import java.util.Scanner;

public class Main {
	public static void main(String args[])  {
	
		Scanner sc = new Scanner(System.in);
		
		int [] M = new int[sc.nextInt()];
		int N = sc.nextInt();
		
		for(int a = 0; a < N;a++) {
			int i = sc.nextInt();
			int j = sc.nextInt();
			int k = sc.nextInt();
			
			for(int b = i-1; b < j;b++) {
				M[b] = k;
			}
		}
		for(int c = 0; c < M.length; c++) {
			System.out.print(M[c]+" ");
		}	
	}
}