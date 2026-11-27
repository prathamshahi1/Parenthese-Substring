
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a parentheses string: ");
        String s = sc.nextLine();

        int length = s.length();
        int[] arr = new int[length];
        int longest = 0;

        for (int i = 1; i < length; i++) {

            if (s.charAt(i) == ')') {

                if (s.charAt(i - 1) == '(') {

                    if (i >= 2) {
                        arr[i] = arr[i - 2] + 2;
                    } else {
                        arr[i] = 2;
                    }

                } else {

                    int openIndex = i - arr[i - 1] - 1;

                    if (openIndex >= 0 && s.charAt(openIndex) == '(') {

                        arr[i] = arr[i - 1] + 2;

                        if (openIndex > 0) {
                            arr[i] = arr[i] + arr[openIndex - 1];
                        }
                    }
                }

                if (arr[i] > longest) {
                    longest = arr[i];
                }
            }
        }

        System.out.println("Longest valid parentheses length: " + longest);

        sc.close();
    }
}
