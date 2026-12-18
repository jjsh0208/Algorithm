import java.io.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String text = br.readLine();

        int[] chess = {1,1,2,2,2,8};
        int[] ary = Arrays.stream(text.split(" ")).mapToInt(Integer::parseInt).toArray();

        for (int i = 0 ; i < ary.length; i++){
                ary[i] = chess[i] - ary[i];
        }
        for (int i : ary){
            System.out.print(i +" ");
        }
        
        br.close();

    }
}