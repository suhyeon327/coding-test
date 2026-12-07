import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int sum = 0;

        for (String a : s.trim().split(" ")) {
            if (s.equals(" ")) {
                break;
            }
            sum++;
        }

        System.out.println(sum);
    }
}