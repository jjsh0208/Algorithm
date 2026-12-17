import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

    private static Stack<Integer> stack = new Stack<>();

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int k = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());

        String line = br.readLine();

        int resultLen = k - n;
        for (int i = 0; i < line.length(); i++) {
            int num = line.charAt(i) - '0';

            if (n == 0) {
                stack.push(num);
                continue;
            }

            while (!stack.isEmpty() && stack.peek() < num && n > 0) {
                stack.pop();
                n--;
            }

            if (stack.size() < resultLen) {
                stack.push(num);
            } else {
                n--;
            }

        }
        StringBuilder sb = new StringBuilder();

        while (!stack.isEmpty())
            sb.append(stack.pop());

        System.out.println(sb.reverse());

    }
}