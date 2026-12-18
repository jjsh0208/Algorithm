import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		Scanner scan = new Scanner(System.in);	
		
		int A = scan.nextInt();
		String Long = "long";
		
		for(int i = 0; i < (A/4); i++) {
			System.out.print(Long+" ");
		}
		System.out.print("int");
	}
}