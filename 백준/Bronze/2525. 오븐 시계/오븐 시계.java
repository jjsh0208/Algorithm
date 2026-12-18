import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		Scanner scan = new Scanner(System.in);
		
		int H = scan.nextInt();
		int M = scan.nextInt();
		int C = scan.nextInt();
		int D = 0;
		
		D = 60 * H + M;
		D += C;
		
		H = (D/60)%24;
		
		M = D%60;
		
		System.out.println(H+" "+M);
		
	}
}