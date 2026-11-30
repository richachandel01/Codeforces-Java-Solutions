
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next().toLowerCase();

        boolean[] alphabet = new boolean[26];

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            alphabet[ch - 'a'] = true;
        }

        boolean isPangram = true;

        for (int i = 0; i < 26; i++) {
            if (!alphabet[i]) {
                isPangram = false;
                break;
            }
        }

        if (isPangram) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        sc.close();
    }
}