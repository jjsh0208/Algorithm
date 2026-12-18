import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

    private static Stack<Integer>[] list;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()); // 음의 수
        int p = Integer.parseInt(st.nextToken()); // 프렛의 수
        int result = 0;

        list = new Stack[7]; // 줄 6개 - index 1~6

        for (int i = 1; i < 7; i++) {
            list[i] = new Stack<>();
        }

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int line = Integer.parseInt(st.nextToken());
            int flet = Integer.parseInt(st.nextToken());

            Stack<Integer> stack = list[line];

            while (!stack.isEmpty() && stack.peek() > flet) {
                stack.pop();
                result++;
            }

            if (!stack.isEmpty() && stack.peek() == flet)
                continue;

            if (flet <= p) {
                stack.push(flet);
                result++;
            }
        }

        System.out.println(result);
    }

}