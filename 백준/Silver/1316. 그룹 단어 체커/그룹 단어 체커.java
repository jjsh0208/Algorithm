import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

       //해당글자 존재했는지 아닌지 체크
        int cnt = Integer.parseInt(br.readLine());
        int c = 0;

        for (int i = 0; i < cnt; i++){
            String text = br.readLine();

            boolean[] check = new boolean[26];
            boolean trigger = true;
            int prev = 0; //이전 문자

            for (int j = 0; j < text.length(); j++){
                int now = text.charAt(j);

                if (prev != now){ //이전의 문자와 다르면
                    if (!check[now - 'a']){ //해당 문자가 등장한적이 없으면 false
                        check[now - 'a'] = true;
                        prev = now;
                    }else{ //등작한 적 있으면
                        trigger = false;
                    }
                }

            }
            
            if (trigger || text.length() == 1){
                c++;
            }
        }
        System.out.println(c);

    }
}