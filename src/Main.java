import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Введите целое число n: ");
    int n = scanner.nextInt();

    if (n < 2) {
        System.out.println("Число должно быть не меньше 2");
    } else {
        boolean isPrime = true;

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            System.out.println("Простое");
        } else {
            System.out.println("Не простое");
        }
    }
    scanner.close();
}
