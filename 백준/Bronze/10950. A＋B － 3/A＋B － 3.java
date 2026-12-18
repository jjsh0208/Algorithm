import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		Scanner scan = new Scanner(System.in);
		
		int T = scan.nextInt();
		
		for(int i = 0; i < T; i++){
			int B = scan.nextInt();
			int C = scan.nextInt();
			System.out.println(B+C);
		}
		
	}
}