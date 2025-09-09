
import java.util.Scanner;

public class UsaComputador {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Computador[] computadores = new Computador[4];

        System.out.println("### CADASTRO DE COMPUTADORES ###");

        System.out.println("\n--- Usando Construtor DEFAULT (setters)");
        for (int i = 0; i < 2; i++) {
            computadores[i] = new Computador();
            System.out.println("\n-> Informações do Computador " + (i + 1) + ":");

            //solicita cada dado e usa os métodos setters para preencher.
            System.out.println("Digite a marca: ");
            computadores[i].setMarca(scanner.nextLine());

            System.out.println("Digite o processador: ");
            computadores[i].setProcessador(scanner.nextLine());

            System.out.println("Digite a memória RAM(GB): ");
            computadores[i].setMemoriaRAM(scanner.nextInt());

            System.out.println("Digite o armazenamento SSD(GB): ");
            computadores[i].setArmazenamentoSSD(scanner.nextInt());

            System.out.println("Digite o preço: ");
            computadores[i].setPreco(scanner.nextDouble());

            scanner.nextLine();
        }

        System.out.println("\n--- Usando Construtor com parâmetros");
        for (int i = 2; i < 4; i++) {
            System.out.println("\n-> Informações do Computador " + (i + 1) + ":");

            //pega todos os dados antes de criar o obj
            System.out.println("Digite a marca: ");
            String marca = scanner.nextLine();

            System.out.println("Digite o processador: ");
            String processador = scanner.nextLine();

            System.out.println("Digite a memória RAM(GB): ");
            int ram = scanner.nextInt();

            System.out.println("Digite o armazenamento SSD(GB): ");
            int ssd = scanner.nextInt();

            System.out.println("Digite o preço: ");
            double preco = scanner.nextDouble();

            scanner.nextLine();

            computadores[i] = new Computador(marca, processador, ram, ssd, preco);
        }

        exibirComputadores(computadores);

        scanner.close();
    }

    public static void exibirComputadores(Computador[] listaComputadores) {
        System.out.println("### EXIBINDO DADOS DOS COMPUTADORES CADASTRADOS ###");

        for (int i = 0; i < listaComputadores.length; i++) {
            if (listaComputadores[i] != null) {
                System.out.println("\n--- Dados do Computador " + (i + 1) + " ---");
                listaComputadores[i].imprimir();
            }
        }
    }
}
