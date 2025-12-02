import java.util.Scanner;
public class ATIVIDADE1 {

    public static void main(String[] args) {
        // Inicializa o Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Array para armazenar as 8 notas anuais (vamos supor 2 notas por bimestre)
        double[] notas = new double[8];
        
        System.out.println("--- 🎓 Sistema de Cálculo de Médias ---");

        // PASSO 1: Receber as 8 notas anuais do aluno
        for (int i = 0; i < 8; i++) {
            // Lógica para exibir qual nota e bimestre estamos pedindo
            int bimestre = (i / 2) + 1;
            int numeroNota = (i % 2) + 1;
            
            System.out.printf("Digite a %dª nota do %dº Bimestre: ", numeroNota, bimestre);
            // Armazena a nota no array
            notas[i] = scanner.nextDouble(); 
        }

        // PASSO 2: Calcular todas as médias

        // --- A. Médias Bimestrais ---
        double media1Bimestre = (notas[0] + notas[1]) / 2.0;
        double media2Bimestre = (notas[2] + notas[3]) / 2.0;
        double media3Bimestre = (notas[4] + notas[5]) / 2.0;
        double media4Bimestre = (notas[6] + notas[7]) / 2.0;

        // --- B. Médias Semestrais ---
        double media1Semestre = (media1Bimestre + media2Bimestre) / 2.0;
        double media2Semestre = (media3Bimestre + media4Bimestre) / 2.0;

        // --- C. Média Final ---
        double somaTotal = media1Bimestre + media2Bimestre + media3Bimestre + media4Bimestre;
        double mediaFinal = somaTotal / 4.0;

        // PASSO 3: Apresentar os resultados de forma clara

        System.out.println("\n--- Apresentação dos Resultados ---");
        
        // Resultados conforme o exemplo
        System.out.println("1º Bimestre: " + String.format("%.1f", media1Bimestre));
        System.out.println("2º Bimestre: " + String.format("%.1f", media2Bimestre));
        System.out.println("1º Semestre: " + String.format("%.1f", media1Semestre));
        System.out.println("3º Bimestre: " + String.format("%.1f", media3Bimestre));
        System.out.println("4º Bimestre: " + String.format("%.1f", media4Bimestre));
        System.out.println("2º Semestre: " + String.format("%.1f", media2Semestre));
        
        System.out.println("-----------------------------------");
        System.out.println("Média Final: " + String.format("%.1f", mediaFinal));
        System.out.println("-----------------------------------");

        // Fechar o Scanner
        scanner.close();
    }
}