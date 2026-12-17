import java.io.IOException;
import java.util.Scanner;
import java.util.Stack;

class Main {

    private static Stack<Integer> stack = new Stack<>();

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        int k = sc.nextInt();
        int n = sc.nextInt();

        String line = sc.next();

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