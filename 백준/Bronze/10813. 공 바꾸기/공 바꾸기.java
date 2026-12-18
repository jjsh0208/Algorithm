import java.util.Scanner;

public class Main {
	public static void main(String args[])  {
	
		Scanner sc = new Scanner(System.in);
		
		int [] M = new int[sc.nextInt()];
		int N = sc.nextInt();
		int num = 0;
		
		for(int x =0; x < M.length; x++){
			M[x] = x+1;
		}
		for(int y = 0; y < N; y++) {
			int i = sc.nextInt();
			int j = sc.nextInt();
			num = M[i-1];
			M[i-1] = M[j-1];
			M[j-1] = num;
		}
		for(int z = 0; z < M.length; z++) {
			System.out.print(M[z]+ " ");
		}
	}
}	