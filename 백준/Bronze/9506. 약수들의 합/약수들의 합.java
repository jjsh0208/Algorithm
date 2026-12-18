import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) throws  IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder  sb = new StringBuilder();
        
        int n;

        while(true){
            n = Integer.parseInt(br.readLine());
            int sum = 0;
            
            if (n == -1) {
                break;
            }

            int[] ary = new int[n];

            for(int i = 1 ; i < n; i++){
                if (n % i == 0) {
                    ary[i - 1] = i;
                    sum += i;
                }
            }

            if (sum != n) {
                sb.append(n + " is NOT perfect.");
            }else{
                sb.append(n + " = 1");
                for(int i = 0; i < ary.length; i++){
                    if (ary[i] != 0 && ary[i] != 1) {
                        sb.append(" + " + ary[i]);
                    }
                }
            }

            sb.append("\n");
            bw.write(sb.toString());
            sb.setLength(0);
        }

        bw.flush();
        br.close();
        bw.close();
    }
}