import java.io.*;


public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        for (int i = 0; i < N; i++){

            for (int j = 1; j < N - i ; j++){
                System.out.print(' ');
            }
            for (int k = 0; k < i + 1; k++){
                System.out.print('*');
            }
            for (int s = 0; s < i; s++){
                System.out.print('*');
            }
            System.out.println();
        }

        for (int i = 1; i < N; i++){
            for (int k = 0; k < i ; k++){
                System.out.print(' ');
            }

            for (int j = 0; j < N -i ; j++){
                System.out.print('*');
            }

            for (int j = 1; j < N -i ; j++){
                System.out.print('*');
            }
            System.out.println();
        }


        br.close();

    }
}