import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        int sum = 0;

        int[] arr = new int[26];

        for (int i = 0; i < 26; i++) {
            if (i < 15) {
                arr[i] = i / 3 + 3;
            } else if (i < 19) {
                arr[i] = 8;
            } else if (i < 22) {
                arr[i] = 9;
            } else {
                arr[i] = 10;
            }
        }

        for (char ch : str.toCharArray()) {
            sum += arr[ch -'A'];
        }

        System.out.println(sum);
    }
}