import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String  text = br.readLine().toUpperCase();

        int [] cnt = new int[26]; //A~Z
        int max = 0;

        char result = '?';

        for (int i = 0 ; i < text.length(); i++){
            int num = text.charAt(i) - 65;
            cnt[num]++;
        }

        for (int i = 0; i < cnt.length; i++){
            if(cnt[i] > max){
                max = cnt[i];
                result = (char) (i + 'A');
            } else if (cnt[i] == max ) {
                result = '?';
            }
        }

        System.out.println(result);

        br.close();
        
    }
}