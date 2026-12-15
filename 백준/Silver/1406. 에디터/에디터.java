import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

    /*
     * L은 왼쪽
     * D는 오른쪽
     * B는 삭제
     * P ? 는 커서 왼쪽에 추가
     */

    private static StringBuilder sb;
    private static StringTokenizer st;
    private static String text;
    private static int n;
    private static Stack<Character> left = new Stack<>(), right = new Stack<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        text = br.readLine();
        n = Integer.parseInt(br.readLine());

        for (int i = 0; i < text.length(); i++) {
            left.push(text.charAt(i));
        }

        while (n-- > 0) {
            st = new StringTokenizer(br.readLine());

            char c = st.nextToken().charAt(0);

            switch (c) {
                case 'L':

                    if (!left.isEmpty()) {
                        right.push(left.pop());
                    }

                    break;

                case 'D':

                    if (!right.isEmpty())
                        left.push(right.pop());
                    break;
                case 'B':

                    if (!left.isEmpty())
                        left.pop();
                    break;
                case 'P':

                    left.push(st.nextToken().charAt(0));
                    break;

            }
        }

        while (!right.isEmpty()) {
            left.push(right.pop());
        }

        sb = new StringBuilder();
        while (!left.isEmpty()) {
            sb.append(left.pop());
        }

        System.out.print(sb.reverse());

    }
}