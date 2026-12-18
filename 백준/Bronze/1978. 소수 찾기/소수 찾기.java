import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws  IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer  st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());

        int x;
        int cnt = 0;

        boolean check = true;

         st = new StringTokenizer(br.readLine(), " ");
        for(int i = 0; i < n; i++){
            x = Integer.parseInt(st.nextToken());

            if (x == 1) {
                continue;
            }

            check = true;
            for(int j = 1; j < x; j++){
                if (j != 1 && x % j == 0) {
                    check = false;
                }
            }
            if (check) {
                cnt++;
            }
        }
        bw.write(String.valueOf(cnt));

        bw.flush();
        br.close();
        bw.close();
    }
}