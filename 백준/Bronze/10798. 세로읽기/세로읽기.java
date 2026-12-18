import java.io.*;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));


        char[][] ary = new char[5][15];

        for (int i = 0; i < ary.length; i++){
            for (int j = 0; j < ary[0].length; j++){
                ary[i][j] = ' ';
            }
        }
        for (int i = 0; i < ary.length; i++){
            String line = br.readLine();
            for (int j = 0; j < line.length(); j++){
                ary[i][j] = line.charAt(j);
            }
        }

        for (int i = 0; i < 15; i++){
            for (int j = 0; j < 5; j++){
                if (ary[j][i] == ' ') continue;
                bw.write(ary[j][i]);
            }
        }

        bw.flush();
        bw.close();
        br.close();
    }
}
