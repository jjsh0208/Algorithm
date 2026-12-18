import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int cnt =  Integer.parseInt(st.nextToken()); //반복횟수

        String text;

        for (int i = 0; i < cnt; i++){
            st = new StringTokenizer(br.readLine(), " ");
            int N = Integer.parseInt(st.nextToken()); // 글자당 반복 횟수
            text = st.nextToken();
            for (int j = 0 ; j < text.length(); j++){
                for (int k = 0; k < N; k++){
                   bw.write(text.charAt(j));
                }
            }

            bw.newLine(); // BufferedWriter를 사용하여 줄바꿈
        }

        bw.flush(); // BufferedWriter 플러시
        bw.close(); // BufferedWriter 닫기
    }
}