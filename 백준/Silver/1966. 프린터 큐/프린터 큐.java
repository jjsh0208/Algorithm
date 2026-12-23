import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

class Main {

    private static Deque<Node> queue = new ArrayDeque<>();

    private static int n, m;
    // n은 큐의 개수
    // m은 궁금한 위치(index)

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int k = Integer.parseInt(br.readLine());

        // m 의 위치의 값이 몇번째로 출력되나
        while (k-- > 0) {
            st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken());
            m = Integer.parseInt(st.nextToken());

            st = new StringTokenizer(br.readLine());

            int max = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                int num = Integer.parseInt(st.nextToken());
                queue.offer(new Node(i, num));

                if (num > max)
                    max = num;
            }

            int result = 0;
            while (!queue.isEmpty()) {
                Node node = queue.poll();

                if (node.num < max) {
                    queue.offer(node);
                } else {
                    result++;
                    if (node.idx == m)
                        break;
                    max = Integer.MIN_VALUE;
                    for (Node nd : queue) {
                        if (nd.num > max)
                            max = nd.num;
                    }

                }
            }

            System.out.println(result);
            queue.clear();
        }
    }

    static class Node {
        int idx;
        int num;

        public Node(int idx, int num) {
            this.idx = idx;
            this.num = num;
        }
    }
}