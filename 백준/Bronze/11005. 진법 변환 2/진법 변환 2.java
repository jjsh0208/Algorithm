import java.io.*;
import java.util.StringTokenizer;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        int N = Integer.parseInt(st.nextToken()); //변환할 문자

        int B = Integer.parseInt(st.nextToken()); //진법

        int temp = 0 ;
        String result = "";

        while(N > 0){ // 전부 나눠서 없으면
            temp=  N % B; //나머지
            if (temp >= 10){
                char c  = (char) (temp + 55);
                result += c;
            }else{
                result += temp;
            }
            N = N/B;
        }

        for (int i = result.length() -1 ; i >= 0; i--){
            bw.write(result.charAt(i));
        }



        bw.flush();
        bw.close();
        br.close();
    }
}