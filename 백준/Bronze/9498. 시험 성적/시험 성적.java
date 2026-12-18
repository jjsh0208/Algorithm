import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException{
		// 90 ~ 100점은 A, 80 ~ 89점은 B, 70 ~ 79점은 C, 60 ~ 69점은 D, 나머지 점수는 F
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String[] str = br.readLine().split(" ");
		
		int A = Integer.parseInt(str[0]);
		
		if(A >= 90) {
			System.out.println("A");
		}
		else if(A >= 80) {
			System.out.println("B");
		}
		else if(A >= 70) {
			System.out.println("C");
		}
		else if(A >= 60) {
			System.out.println("D");
		}
		else {
			System.out.println("F");
		}
	}	
}