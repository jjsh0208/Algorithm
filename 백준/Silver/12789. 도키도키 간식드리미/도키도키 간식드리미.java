import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

class Main {

    private static Deque<Integer> stack = new ArrayDeque<>();
    private static int n, cnt = 1;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(st.nextToken());

            if (num == cnt) {
                cnt++;
            } else {
                stack.push(num);
            }

            while (!stack.isEmpty() && stack.peek() == cnt) {
                stack.pop();
                cnt++;
            }
        }

        if (stack.isEmpty())
            System.out.print("Nice");
        else
            System.out.print("Sad");
    }
}