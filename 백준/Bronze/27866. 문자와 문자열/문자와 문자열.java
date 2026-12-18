import java.util.Scanner;

public class Main {
	public static void main(String args[])  {
		Scanner sc = new Scanner(System.in);
		
		String A = sc.next();
		
		int B = sc.nextInt();
		
		String [] arrA = A.split("");
		
		for(int i = 0; i < arrA.length; i++) {
			if((i+1) == B) {
				System.out.println(arrA[i]);
			}
		}
	}	
}