import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws  IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

       int n = Integer.parseInt(st.nextToken());

       int[] a = new int[n];
       int[] b = new int[n];

       
       for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            a[i] = Integer.parseInt(st.nextToken()); 
            b[i] = Integer.parseInt(st.nextToken()); 
       }

       Arrays.sort(a);
       Arrays.sort(b);

       bw.write(String.valueOf((a[0] - a[n-1]) * (b[0] - b[n-1]) ));


        bw.flush();
        br.close();
        bw.close();
    }
}