import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

class Main {

    private static Deque<Character> stack = new ArrayDeque<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String line;
        while ((line = br.readLine()) != null) {
            boolean trigger = true;
            char[] charArray = line.toCharArray();

            if (charArray[0] == '.')
                break;

            for (char c : charArray) {

                if (c == '(' || c == '[') {
                    stack.push(c);
                } else if (c == ')') {
                    if (stack.isEmpty() || stack.peek() != '(') {
                        trigger = false;
                        break;
                    }
                    stack.pop();
                } else if (c == ']') {
                    if (stack.isEmpty() || stack.peek() != '[') {
                        trigger = false;
                        break;
                    }
                    stack.pop();
                }

            }

            if (stack.isEmpty() && trigger)
                System.out.println("yes");
            else
                System.out.println("no");

            stack.clear();
        }
    }
}