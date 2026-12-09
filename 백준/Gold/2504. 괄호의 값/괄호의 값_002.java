import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

class Main {

    /*
     * 소괄호로만 이뤄진 짝은 2
     * 대괄호로만 이뤄진 짝은 3
     * 소괄호 안의 x 값은 2x 값
     * 대괄호 안의 x 값은 3x 값
     * 
     * 괄호안의 결과값들은 + 로 종합
     */

    private static Stack<Character> stack = new Stack<>();
    private static int result, value;

    // value는 열려있는 괄호들이 만들어내는 값

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char[] line = br.readLine().toCharArray();

        value = 1;
        result = 0;

        for (int i = 0; i < line.length; i++) {
            char c = line[i];
            if (c == '(') {
                value *= 2;
                stack.push(c);
            } else if (c == '[') {
                value *= 3;
                stack.push(c);
            } else if (c == ')') {

                if (stack.isEmpty() || stack.peek() != '(') {
                    result = 0;
                    break;

                } else if (line[i - 1] == '(') {
                    result += value;
                }
                stack.pop();
                value /= 2;

            } else if (c == ']') {

                if (stack.isEmpty() || stack.peek() != '[') {
                    result = 0;
                    break;
                } else if (line[i - 1] == '[') {
                    result += value;
                }
                stack.pop();
                value /= 3;
            }

        }

        System.out.print(stack.isEmpty() ? result : 0);

    }
}