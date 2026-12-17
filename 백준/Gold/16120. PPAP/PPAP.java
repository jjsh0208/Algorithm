import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

class Main {

    private static Stack<Character> stack = new Stack<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            stack.push(c);

            if (stack.size() >= 4) {
                int last = stack.size() - 1;

                if (stack.get(last) == 'P'
                        && stack.get(last - 1) == 'A'
                        && stack.get(last - 2) == 'P'
                        && stack.get(last - 3) == 'P') {

                    stack.pop();
                    stack.pop();
                    stack.pop();
                }
            }
        }

        if (stack.size() == 1 && stack.peek() == 'P') {
            System.out.print("PPAP");
        } else {
            System.out.print("NP");
        }

    }
}