import java.io.*;
import java.util.StringTokenizer;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine() , " ");
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[][] ary1 = new int[N][M];

        for (int i = 0; i < ary1.length; i++){
            st = new StringTokenizer(br.readLine(), " ");
            for (int j = 0; j < ary1[0].length; j++){
                ary1[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        for (int i = 0; i < ary1.length; i++){
            st = new StringTokenizer(br.readLine(), " ");
            for (int j = 0; j < ary1[0].length; j++){
                ary1[i][j] += Integer.parseInt(st.nextToken());
            }
        }

        for (int i = 0; i < ary1.length; i++){
            for (int j = 0; j < ary1[0].length; j++){
                bw.write(ary1[i][j] +" ");
            }
            bw.newLine();
        }

        bw.flush();
        bw.close();
        br.close();
    }
}
