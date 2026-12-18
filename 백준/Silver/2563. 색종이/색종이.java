import java.io.*;
import java.util.StringTokenizer;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[][] ary= new int[100][100];

        int cnt = Integer.parseInt(st.nextToken());

        int result = 0;

        for (int i = 0; i < cnt; i++){
            st = new StringTokenizer(br.readLine() , " ");
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());

            for (int j = x; j < x + 10; j++){
                for (int k = y; k < y + 10; k++){
                    ary[j][k] = 1;
                }
            }
        }

        for (int i = 0 ; i < ary.length; i++){
            for (int j = 0; j < ary[i].length; j++){
                if (ary[i][j] == 1){
                    result += ary[i][j];
                }
            }
        }
        bw.write(String.valueOf(result));

        bw.flush();
        bw.close();
        br.close();
    }
}
