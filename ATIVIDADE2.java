import java.util.Scanner;

public class ATIVIDADE2 { // <<<< O nome da classe DEVE ser ATIVIDADE2, igual ao nome do seu arquivo

    public static void main(String[] args) {
        // Inicializa o Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- 🌡️ Conversor de Temperatura ---");

        // 1. Receber a temperatura em Celsius do usuário
        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // 2. Realizar os cálculos de conversão
        // Fórmula para Fahrenheit: (°C * 9/5) + 32
        // Usamos 9.0/5.0 para garantir que a divisão seja decimal
        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;

        // Fórmula para Kelvin: (°C + 273.15)
        double kelvin = celsius + 273.15;

        // 3. Exibir os resultados de forma clara e informativa

        System.out.println("\n--- Resultados da Conversão ---");
        
        // Exibição conforme o exemplo:
        System.out.println("Temperatura em Celsius: " + String.format("%.1f", celsius) + " °C");
        System.out.println("Temperatura em Fahrenheit: " + String.format("%.1f", fahrenheit) + " °F");
        System.out.println("Temperatura em Kelvin: " + String.format("%.2f", kelvin) + " K");
        
        System.out.println("------------------------------------");

        // Fechar o Scanner
        scanner.close();
    }
}