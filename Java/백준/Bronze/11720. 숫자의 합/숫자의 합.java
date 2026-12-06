import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        sc.nextLine();
        String num = sc.nextLine();
        int sum = 0;

        for (int i = 0; i < n; i++) {
            int a = num.charAt(i) - '0';
            sum += a;
        }

        System.out.println(sum);
    }
}