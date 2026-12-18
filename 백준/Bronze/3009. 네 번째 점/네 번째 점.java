import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws  IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        
        int[] ary1  = {Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())};
        st = new StringTokenizer(br.readLine(), " ");
        int[] ary2  = {Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())};
        st = new StringTokenizer(br.readLine(), " ");
        int[] ary3  = {Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())};

        int x = 0;
        int y = 0;


        if (ary1[0] == ary2[0]) {
            x = ary3[0];
        }
        if (ary1[0] == ary3[0]) {
            x = ary2[0];
        }
        if (ary2[0] == ary3[0]) {
            x = ary1[0];
        }

        if (ary1[1] == ary2[1]) {
            y = ary3[1];
        }
        if (ary1[1] == ary3[1]) {
            y = ary2[1];
        }
        if (ary2[1] == ary3[1]) {
            y = ary1[1];
        }

        bw.write(String.valueOf(x +" "+ y));


        bw.flush();
        br.close();
        bw.close();
    }
}
