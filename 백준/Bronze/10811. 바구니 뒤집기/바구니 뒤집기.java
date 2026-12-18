import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        int N =  Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int [] ary = new int[N];

        int a;
        int b;

        for (int i = 0; i < ary.length; i++){
            ary[i] = i + 1;
        }

        for (int i = 0; i < M; i++){
            st = new StringTokenizer(br.readLine(), " ");
            a = Integer.parseInt(st.nextToken()) -1;
            b = Integer.parseInt(st.nextToken()) -1;

            while(a<b) {
                int temp = ary[a];
                ary[a] = ary[b];
                ary[b] = temp;
                a++;
                b--;

            }
        }
        br.close();

        for (int i : ary) {
            bw.write(i + " ");
        }
        bw.flush();
        bw.close(); // Close the BufferedWriter
    }
}