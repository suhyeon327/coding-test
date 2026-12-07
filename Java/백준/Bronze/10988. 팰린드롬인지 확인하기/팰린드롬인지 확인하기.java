import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String w = br.readLine();
        int a = 0;
        int b = w.length() - 1;

        while (a < b) {
            if (w.charAt(a) != w.charAt(b)) {
                System.out.println(0);
                return;
            }
            a++;
            b--;
        }

        System.out.println(1);
    }
}