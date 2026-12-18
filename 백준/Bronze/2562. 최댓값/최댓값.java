import java.util.Scanner;

public class Main {
	public static void main(String args[])  {
		Scanner scan = new Scanner(System.in);
		int[] number = new int [9];
		int count = 0;
		for(int i = 0; i < number.length; i++) {
			number[i] = scan.nextInt();
		}
		int MAX = number[0];
		
		for(int j = 0; j < number.length; j++){
			if(number[j] > MAX) {
				MAX = number[j];
				count = j;
			}
		}
		System.out.println(MAX);
		System.out.println(count+1);
		
	}
}	