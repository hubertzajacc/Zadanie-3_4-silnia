import java.util.Scanner;

public class Zadanie3_4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj liczbę naturalną (np. od 0 do 20): ");
        int n = scanner.nextInt(); // Wczytanie liczby od użytkownika

        // Silnia jest zdefiniowana tylko dla liczb nieujemnych
        if (n < 0) {
            System.out.println("Błąd: Silnia nie istnieje dla liczb ujemnych!");
        } else {
            long silnia = 1; // Zmienna przechowująca wynik (0! oraz 1! wynosi 1)

            // Pętla mnożąca kolejne liczby od 1 do n
            for (int i = 1; i <= n; i++) {
                silnia *= i; // To samo co: silnia = silnia * i
            }

            System.out.println(n + "! = " + silnia);
        }

        scanner.close();
    }
}