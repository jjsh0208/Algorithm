import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

class Main {

    private static Stack<Integer> lenghtStack = new Stack<>();
    private static Stack<Integer> reperatStack = new Stack<>();

    private static String line;
    private static int result;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        line = br.readLine();
        int len = 0;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '(') {
                // 1의 자리까지만 놔두고 따로 저장
                // 1의 자리도 별도로 저장

                lenghtStack.pop();
                lenghtStack.push(-1);
                reperatStack.push(line.charAt(i - 1) - '0');
            } else if (c == ')') {
                // (가 나올 때 까지 길이 조립

                while (!lenghtStack.isEmpty() && lenghtStack.peek() != -1) {
                    len += lenghtStack.pop();
                }
                lenghtStack.pop(); // ( 제거

                lenghtStack.push(reperatStack.pop() * len);
                len = 0;

            } else { // 길이 1 추가
                lenghtStack.push(1);
            }
        }

        while (!lenghtStack.isEmpty()) {
            result += lenghtStack.pop();
        }

        System.out.print(result);
    }
}