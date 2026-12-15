import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String word = br.readLine().toUpperCase();
        int[] al = new int[26];

        for (char ch : word.toCharArray()) {
            al[ch - 'A']++;
        }

        int max = 0;
        int count = 0;
        int index = 0;

        for (int i = 0; i < al.length; i++) {
            if (max == al[i]) {
                count++;
            } else if (al[i] > max) {
                max = al[i];
                count = 0;
                index = i;
            }
        }

        if (count > 0) {
            System.out.println("?");
        } else {
            System.out.println((char) (index + 'A'));
        }
    }
}