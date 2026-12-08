import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

class Main {

    private static Stack<Integer> stack = new Stack<>();
    private static StringBuilder sb = new StringBuilder();

    private static int[] sequence;
    private static int n, m, idx;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 수는 무조건 1 ~ n 까지
        // for문으로 뽑으면됨
        n = Integer.parseInt(br.readLine());
        sequence = new int[n];

        m = 1;
        idx = 0;

        for (int i = 0; i < n; i++) {
            sequence[i] = Integer.parseInt(br.readLine());
        }

        while (true) {

            if (!stack.isEmpty() && stack.peek() > sequence[idx]) {
                System.out.println("NO");
                break;
            }

            if (idx == n)
                break;

            while (sequence[idx] >= m) {
                stack.push(m++);
                sb.append('+').append("\n");
            }

            if (!stack.isEmpty() && stack.peek() == sequence[idx]) {
                idx++;
                stack.pop();
                sb.append('-').append("\n");
            }

        }

        if (stack.isEmpty()) {
            System.out.print(sb);
        }

    }
}