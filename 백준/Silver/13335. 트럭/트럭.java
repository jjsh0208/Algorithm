import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

class Main {

    // 다리위에는 w대의 트럭만 동시에 올라갈 수 있다
    // 다리 길이는 w 단위길이 , 트럭은 한칸씩 이동
    // 동시에 다리위에 올라갈 수 있는 트럭의 무게는 L보다 작거나 같아야한다
    // 다리위에 완전히 올라가지못한 트럭의 무게는 다리위의 무게에 합하지않음

    private static Deque<Integer> queue = new ArrayDeque<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()); // 트럭의 수
        int w = Integer.parseInt(st.nextToken()); // 다리 길이
        int l = Integer.parseInt(st.nextToken()); // 다리가 버티는 무게
        int bridgeWeight = 0; // 현재 다리 위의 무게
        int cnt = 0; // 결과값

        // w 만큼 이동
        // 한번에 1칸식 이동

        for (int i = 0; i < w; i++) {
            queue.offer(0);
        }

        st = new StringTokenizer(br.readLine());
        while (n-- > 0) {

            cnt++;
            bridgeWeight -= queue.pop();

            int truck = Integer.parseInt(st.nextToken()); // 트럭의 무게

            while ((bridgeWeight + truck) > l) {
                cnt++;
                bridgeWeight -= queue.pop();
                queue.offer(0);
            }

            queue.offer(truck);
            bridgeWeight += truck;

        }

        System.out.println(cnt + w);
    }

}