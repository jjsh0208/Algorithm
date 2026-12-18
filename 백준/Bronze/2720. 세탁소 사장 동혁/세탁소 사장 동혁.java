import java.io.*;
import java.util.StringTokenizer;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int[] change = {25,10,5,1};
        int cnt = Integer.parseInt(st.nextToken());

        for (int i = 0 ; i < cnt; i++){
            st = new StringTokenizer(br.readLine(), " ");
            int num = Integer.parseInt(st.nextToken());

            bw.write(num / change[0] + " ");
            num %= change[0];
            bw.write(num / change[1] + " ");
            num %= change[1];
            bw.write(num / change[2] + " ");
            num %= change[2];
            bw.write(num / change[3] + " ");
            num %= change[3];
            bw.newLine();
        }

        bw.flush();
        bw.close();
        br.close();
    }
}