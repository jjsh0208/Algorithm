import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //글자 뒤에 =나 - 포함되어있으면 한글자로 인식
        // dz=는 하나로 인식
        //ij , nj 는 하나로 인식
        String [] tests = {"c=","c-","dz=","d-","lj","nj","s=","z="};



        String text = br.readLine();

        for (int i = 0 ; i < tests.length; i++){
            if (text.contains(tests[i])){
              text =  text.replace(tests[i] , "!");
            }
        }


        System.out.println(text.length());
        br.close();
    }
}