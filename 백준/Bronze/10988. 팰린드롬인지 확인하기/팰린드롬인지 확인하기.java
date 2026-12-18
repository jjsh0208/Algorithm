import java.io.*;


public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        char[] text = bf.readLine().toCharArray();
        int cnt = text.length / 2;

        for (int i = 0; i < cnt; i++) {
            if (text[i] != text[text.length - i - 1]) {
                System.out.println(0);  // 팰린드롬이 아니면 0을 출력
                return;
            }
        }
        System.out.println(1);  // 팰린드롬이면 1을 출력
    }
}