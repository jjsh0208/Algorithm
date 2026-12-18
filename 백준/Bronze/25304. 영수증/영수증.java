import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		Scanner scan = new Scanner(System.in);	
		int sum = scan.nextInt();
		int A = scan.nextInt();
		int total = 0;
		
		for(int i = 0; i < A; i++) {
			int X = scan.nextInt();
			int Y = scan.nextInt();
			total += (X*Y);
		}
		if(sum == total) {
			System.out.println("Yes");
		}
		else {
			System.out.println("No");
		}
	}
}