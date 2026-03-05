import java.util.Scanner;
/**
 * 10. Wzorując się na przykładzie 4, napisz program Woda, który po wprowadzeniu przez
 * użytkownika temperatury wody w stopniach Celsjusza, wypisze jej stan skupienia:
 * • 0 lub poniżej 0 – stały
 * • powyżej 0 a poniżej 100 – ciekły
 * • powyżej 100 lub równy 100 – gazowy
 */
public class Woda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Proszę o wprowadzenię temperatury wody w stopniach Celsjusza: ");
        int n = sc.nextInt();
        String stan;
        if (n <= 0) stan = "stały";
        else stan = (n > 0 && n < 100) ? "ciekły" : "gazowy";
        System.out.println(stan);
    }
}