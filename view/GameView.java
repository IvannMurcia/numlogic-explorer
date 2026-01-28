package view;

import java.util.Scanner;
import model.Difficulty;

public class GameView {

    private final Scanner scanner = new Scanner(System.in);

    public String requestPlayerName() {
        System.out.print("Ingresa tu nombre: ");
        return scanner.nextLine();
    }

    public Difficulty requestDifficulty() {
        System.out.println("Selecciona dificultad:");
        System.out.println("1. Fácil");
        System.out.println("2. Medio");
        System.out.println("3. Difícil");

        while (true) {
            System.out.print("Opción: ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1": return Difficulty.FACIL;
                case "2": return Difficulty.MEDIO;
                case "3": return Difficulty.DIFICIL;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    public String requestNumber() {
    while (true) {
        System.out.print("Ingresa un número: ");
        String input = scanner.nextLine().trim();

        if (!input.isEmpty()) {
            return input;
        }
    }
}


    public void showError() {
        System.out.println("Debes ingresar un número válido.");
    }

    public void showHigher() {
        System.out.println("El número secreto es MAYOR.");
    }

    public void showLower() {
        System.out.println("El número secreto es MENOR.");
    }

    public void showOutOfRange(int min, int max) {
        System.out.println("El número debe estar entre " + min + " y " + max + ".");
    }

    public void showSuccess(String name, int attempts) {
        System.out.println("¡Felicitaciones " + name +
                "! Adivinaste en " + attempts + " intentos.");
    }

    public void showMotivation() {
        System.out.println("¡Sigue intentando!");
    }

    public boolean askRestart() {
    while (true) {
        System.out.print("¿Deseas jugar otra vez? (s/n): ");
        String input = scanner.nextLine().trim();

        if (input.equalsIgnoreCase("s")) return true;
        if (input.equalsIgnoreCase("n")) return false;

        System.out.println("Respuesta inválida. Usa s o n.");
    }
    }


    public void showAnalytics(int attempts, long timeSeconds, double efficiency) {
        System.out.println("Resumen de desempeño:");
        System.out.println("Intentos: " + attempts);
        System.out.println("Tiempo: " + timeSeconds + " segundos");
        System.out.printf("Eficiencia: %.2f%%\n", efficiency);
    }
}
