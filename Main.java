package atividade2;

import java.util.Scanner;

class atividade2 {
    public static void main(String[] args) {
        // Criar scanner para entrada de dados
        Scanner scanner = new Scanner(System.in);

        // Solicitar ao usuário a temperatura em Celsius
        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // Realizar as conversões
        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        // Exibir os resultados
        System.out.println("\n--- Conversão de Temperatura ---");
        System.out.printf("Temperatura em Celsius: %.2f °C\n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.2f °F\n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K\n", kelvin);

        // Fechar o scanner
        scanner.close();
    }
}