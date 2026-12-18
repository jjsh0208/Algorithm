import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");

        String x = st.nextToken();
        String y = st.nextToken();

       int n1 =  Integer.parseInt(x.substring(2) + x.substring(1,2) + x.substring(0,1));
       int n2 =  Integer.parseInt(y.substring(2) + y.substring(1,2) + y.substring(0,1));

        if (n1 > n2) {
            bw.write(String.valueOf(n1));
        } else {
            bw.write(String.valueOf(n2));
        }
        
        bw.flush();
        bw.close();

    }
}