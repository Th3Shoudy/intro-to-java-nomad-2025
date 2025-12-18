import java.io.IOException;
import java.util.Scanner;

public class Beec1013 {

    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

        int maior = A;

        if (B > maior) {
            maior = B;
        }
        if (C > maior) {
            maior = C;
        }

        System.out.printf("%d eh o maior%n", maior);

        sc.close();
    }
}
