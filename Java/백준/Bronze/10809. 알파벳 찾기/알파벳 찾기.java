import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int[] arr = new int[26];
        Arrays.fill(arr, -1);

        String word = sc.nextLine();

        for (int i = 0; i < word.length(); i++) {
            int n = word.charAt(i) - 97;
            if (arr[n] == -1) {
                arr[n] = i;
            }
        }
        
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}