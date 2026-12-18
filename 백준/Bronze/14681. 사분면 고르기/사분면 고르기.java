import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException{
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		
		
		int X = Integer.parseInt(input.readLine());
		int Y = Integer.parseInt(input.readLine());
		
		if(X > 0){
			if(Y > 0) {
				System.out.println("1");
			}
			else {
				System.out.println("4");
			}
		}
		if(X < 0){
			if(Y > 0) {
				System.out.println("2");
			}
			else {
				System.out.println("3");
			}
		}
	}	
}