import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

class Main {

    private static int n;
    private static ArrayList<Integer> stack;
    private static int top = -1;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        n = Integer.parseInt(br.readLine());

        stack = new ArrayList<>();

        while (n-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int num = Integer.parseInt(st.nextToken());

            switch (num) {
                case 1:
                    push(Integer.parseInt(st.nextToken()));
                    break;
                case 2:
                    System.out.println(pop());
                    break;
                case 3:
                    System.out.println(stack.size());
                    break;
                case 4:
                    System.out.println(isEmpty());
                    break;
                case 5:
                    System.out.println(peek());
                    break;
                default:
                    break;
            }
        }
    }

    private static void push(int value) {
        stack.add(value);
        top++;
    }

    private static int pop() {
        if (isEmpty() == 1) {
            return -1;
        }
        return stack.remove(top--);
    }

    private static int peek() {
        if (isEmpty() == 1) {
            return -1;
        }
        return stack.get(top);
    }

    private static int isEmpty() {
        return top == -1 ? 1 : 0;
    }

}