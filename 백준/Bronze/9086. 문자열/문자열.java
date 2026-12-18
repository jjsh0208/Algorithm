import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int num = sc.nextInt();
		String [] B = new String[num];
		
		
		for(int i = 0; i < B.length; i++) {
			B[i] = sc.next();
		}
		for(int i = 0; i < B.length; i++) {
			System.out.println(B[i].charAt(0)+""+B[i].charAt(B[i].length() -1));
			
		}
	}
}