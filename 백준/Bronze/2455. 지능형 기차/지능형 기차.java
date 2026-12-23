import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
    static final int stage = 4;

    public static void main(String[] args) throws IOException {

        // 기차 총 4개
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int sum = 0;
        int[] result = new int[stage];

        for (int i = 0; i < stage; i++) {
            st = new StringTokenizer(br.readLine());

            int n = Integer.parseInt(st.nextToken()); // 내린 사람
            int m = Integer.parseInt(st.nextToken()); // 탄 사람

            sum += m - n;

            result[i] = sum;
        }

        System.out.println(Arrays.stream(result).max().orElseThrow());

    }
}