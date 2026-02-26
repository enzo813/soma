import java.util.Scanner;

public class enzin {
    public static void main(String[] args) {
        int a, b, c;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro número:");
        a = scanner.nextInt();

        System.out.println("Digite o segundo número:");
        b = scanner.nextInt();

        c = a + b;

        System.out.println("O resultado é: " + c);

        scanner.close();
    }
}
