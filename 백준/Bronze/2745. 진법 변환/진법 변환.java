import java.io.*;
import java.util.StringTokenizer;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        String N = st.nextToken(); //변환할 문자

        int B = Integer.parseInt(st.nextToken()); //진법

        int temp = 1; //곱할 수
        int result = 0; //결과값


        for (int i = N.length() - 1; i >= 0; i--){
            char c = N.charAt(i);
            if (c >= 'A' && c <= 'Z'){
                result += (c - 55) * temp;
            }else{
                result += (c - 48) * temp;
            }
            temp *= B;
        }

        bw.write(String.valueOf(result));
        
        bw.flush();
        bw.close();
        br.close();
    }
}
