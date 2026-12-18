import java.io.*;
import java.util.StringTokenizer;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st;

        int[][] ary = new int[9][9];

        int maxX = 0 , maxY = 0;
        int max = 0;

        for (int i = 0; i < ary.length; i++){
            st = new StringTokenizer(br.readLine(), " ");
            for (int j = 0; j < ary[0].length; j++){
                ary[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        for (int i = 0; i < ary.length; i++){
            for (int j = 0; j < ary[0].length; j++){
                if (ary[i][j] > max){
                   max = ary[i][j];
                   maxX = i;
                   maxY = j;
                }
            }
        }
        
        bw.write(String.valueOf(max));
        bw.newLine();
        bw.write((maxX + 1) + " " + (maxY + 1));


        bw.flush();
        bw.close();
        br.close();
    }
}

