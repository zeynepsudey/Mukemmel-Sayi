import java.util.Scanner;
public class mukemmelSayi {
    public static void main(String[] args) {

        Scanner inp = new Scanner(System.in);

        int n;
        int total = 0;

        System.out.print("Bir sayı giriniz: ");
        n = inp.nextInt();

        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                total += i;
            }
        }
            if (total == n){
                System.out.println(n + " sayısı mükemmel sayıdır.");
            } else {
                System.out.println(n + " sayısı mükemmel sayı değildir.");
            }
        }
    }