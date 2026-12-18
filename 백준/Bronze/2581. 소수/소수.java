import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) throws  IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());
        int m = Integer.parseInt(br.readLine());

        int sum = 0;
        int min = Integer.MAX_VALUE;

        boolean check;

        for(int i = n; i <= m; i++){
            check = true;

            if (i == 1) {
                check = false;
                continue;
            }

            for(int j = 2; j < i; j++){
                if (i % j == 0) {
                    check = false;
                }
            }

            if (check) {
                sum += i;
                if (i < min) {
                    min = i;
                }
            }
        }
        if (sum == 0) {
            bw.write(String.valueOf(-1));
        }else{
            bw.write(String.valueOf(sum));
            bw.newLine();
            bw.write(String.valueOf(min));
        }

        bw.flush();
        br.close();
        bw.close();
    }
}
