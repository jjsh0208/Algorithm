import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

class Main {

    private static int n;
    private static Stack<Character> left = new Stack<>(), right = new Stack<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        n = Integer.parseInt(br.readLine());

        // 커서를 어떻게 표현할것이냐
        // 문자를 입력하거나 지우는 스택
        // 커서를 다루는 스택

        while (n-- > 0) {
            String line = br.readLine();
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);

                switch (c) {
                    case '<':

                        if (!left.isEmpty())
                            right.push(left.pop());

                        break;

                    case '>':

                        if (!right.isEmpty())
                            left.push(right.pop());
                        break;

                    case '-':

                        if (!left.isEmpty())
                            left.pop();
                        break;

                    default: // 문자인 경우
                        left.push(c);
                        break;
                }
            }

            while (!right.isEmpty())
                left.push(right.pop());

            while (!left.isEmpty())
                sb.append(left.pop());

            System.out.println(sb.reverse());
        }

    }
}