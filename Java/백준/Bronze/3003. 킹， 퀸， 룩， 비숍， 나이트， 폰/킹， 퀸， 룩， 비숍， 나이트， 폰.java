import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < 6; i++) {
            if (i < 2) {
                System.out.print(1 - Integer.parseInt(st.nextToken()) + " ");
            } else if (i < 5) {
                System.out.print(2 - Integer.parseInt(st.nextToken()) + " ");
            } else {
                System.out.print(8 - Integer.parseInt(st.nextToken()) + " ");
            }
        }
    }
}