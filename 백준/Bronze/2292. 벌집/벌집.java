import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws  IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        
        int cnt = 1; //결과값
        int range = 2; //최소 2회 1이면 바로 반환

        if (n == 1) {
            System.out.println(1);
            return;
        }

        while(range <= n){
            range += 6 * cnt;
            cnt++;
        }
        System.out.println(cnt);


    }
}