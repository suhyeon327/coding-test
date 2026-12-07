import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        StringBuilder a = new StringBuilder(st.nextToken());
        StringBuilder b = new StringBuilder(st.nextToken());

        int numA = Integer.parseInt(a.reverse().toString());
        int numB = Integer.parseInt(b.reverse().toString());

        System.out.println(Math.max(numA, numB));


    }
}