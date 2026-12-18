import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        String text = br.readLine();

        StringTokenizer st = new StringTokenizer(text," ");

        bw.write(String.valueOf(st.countTokens()));

        bw.flush();
        bw.close();

    }
}