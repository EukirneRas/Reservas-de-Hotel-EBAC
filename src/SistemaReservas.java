import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Sistema de Controle de Reservas de Hotel.
 *
 * Programa de console que permite cadastrar, listar, buscar e ordenar
 * reservas de hóspedes, utilizando um vetor de tamanho fixo como
 * estrutura de armazenamento.
 *
 * Conceitos aplicados: orientação a objetos, vetores, laços (for, while,
 * do-while), condições (if/else, switch), encapsulamento e
 * desacoplamento em métodos auxiliares.
 */
public class SistemaReservas {

    // Vetor fixo de reservas (capacidade máxima definida em CAPACIDADE_MAXIMA)
    private static final int CAPACIDADE_MAXIMA = 10;
    private final Reserva[] reservas = new Reserva[CAPACIDADE_MAXIMA];
    private int totalReservas = 0; // contador de reservas efetivamente cadastradas

    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        SistemaReservas sistema = new SistemaReservas();
        sistema.executar();
    }

    /**
     * Loop principal do programa: exibe o menu e direciona para a ação
     * escolhida até que o usuário decida sair (opção 5).
     */
    public void executar() {
        int opcao;

        // do-while: garante que o menu seja exibido pelo menos uma vez
        do {
            exibirMenu();
            opcao = lerOpcaoMenu();

            switch (opcao) {
                case 1:
                    novaReserva();
                    break;
                case 2:
                    listarReservas();
                    break;
                case 3:
                    buscarReservaPorNome();
                    break;
                case 4:
                    ordenarReservasPorDias();
                    break;
                case 5:
                    System.out.println("\nEncerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("\nOpção inválida! Escolha uma opção entre 1 e 5.");
            }

        } while (opcao != 5);

        scanner.close();
    }

    // ============================ MENU ============================

    private void exibirMenu() {
        System.out.println("\n===== SISTEMA DE CONTROLE DE RESERVAS DE HOTEL =====");
        System.out.println("1 - Nova reserva");
        System.out.println("2 - Listar reservas");
        System.out.println("3 - Buscar reserva por nome do hóspede");
        System.out.println("4 - Ordenar reservas por número de dias (decrescente)");
        System.out.println("5 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    /**
     * Lê a opção do menu de forma segura, tratando entradas não numéricas
     * sem derrubar o programa.
     */
    private int lerOpcaoMenu() {
        int opcao;
        try {
            opcao = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            opcao = -1; // valor inválido, será tratado no default do switch
        }
        return opcao;
    }

    // ========================= NOVA RESERVA =========================

    private void novaReserva() {
        System.out.println("\n--- Nova Reserva ---");

        // Condição simples se/senão: verifica se ainda há espaço no vetor
        if (totalReservas >= CAPACIDADE_MAXIMA) {
            System.out.println("Capacidade máxima de " + CAPACIDADE_MAXIMA + " reservas atingida. "
                    + "Não é possível cadastrar novas reservas.");
            return;
        }

        String nome = lerTexto("Nome do hóspede: ");
        String tipoQuarto = lerTipoQuarto();
        int dias = lerInteiroValidado("Número de dias de estadia: ", 1);
        double diaria = lerDoubleValidado("Valor da diária (R$): ", 0.0);

        Reserva reserva = new Reserva(nome, tipoQuarto, dias, diaria);
        reservas[totalReservas] = reserva;
        totalReservas++;

        System.out.println("\nReserva cadastrada com sucesso!");
        System.out.println(reserva);
    }

    /**
     * Pede o tipo de quarto e sugere as opções mais comuns via switch,
     * apenas para padronizar a exibição (aceita qualquer texto digitado).
     */
    private String lerTipoQuarto() {
        System.out.println("Tipos de quarto sugeridos: Standard / Luxo / Presidencial");
        String tipo = lerTexto("Tipo do quarto: ");

        // Uso de switch para normalizar a capitalização dos tipos mais comuns
        switch (tipo.trim().toLowerCase()) {
            case "standard":
                return "Standard";
            case "luxo":
                return "Luxo";
            case "presidencial":
                return "Presidencial";
            default:
                return tipo.trim(); // permite tipos personalizados
        }
    }

    // ========================= LISTAGEM =========================

    private void listarReservas() {
        System.out.println("\n--- Reservas Cadastradas ---");

        if (totalReservas == 0) {
            System.out.println("Nenhuma reserva cadastrada até o momento.");
            return;
        }

        // for: percorre somente as posições realmente preenchidas do vetor
        for (int i = 0; i < totalReservas; i++) {
            System.out.println((i + 1) + ") " + reservas[i]);
        }

        System.out.printf("Total de reservas: %d/%d%n", totalReservas, CAPACIDADE_MAXIMA);
    }

    // ========================= BUSCA =========================

    private void buscarReservaPorNome() {
        System.out.println("\n--- Buscar Reserva por Nome ---");

        if (totalReservas == 0) {
            System.out.println("Nenhuma reserva cadastrada até o momento.");
            return;
        }

        String termoBusca = lerTexto("Digite parte do nome do hóspede: ").toLowerCase();

        boolean encontrou = false;
        int contadorResultados = 0;

        // while: percorre o vetor até o fim procurando ocorrências do termo
        int i = 0;
        while (i < totalReservas) {
            String nomeAtual = reservas[i].getNomeHospede().toLowerCase();

            if (nomeAtual.contains(termoBusca)) {
                if (!encontrou) {
                    System.out.println("Resultados encontrados:");
                    encontrou = true;
                }
                contadorResultados++;
                System.out.println(contadorResultados + ") " + reservas[i]);
            }
            i++;
        }

        if (!encontrou) {
            System.out.println("Nenhum hóspede encontrado com o nome informado.");
        }
    }

    // ========================= ORDENAÇÃO =========================

    /**
     * Ordena o vetor de reservas por número de dias, em ordem decrescente,
     * usando o algoritmo de ordenação por seleção (selection sort).
     */
    private void ordenarReservasPorDias() {
        System.out.println("\n--- Ordenar Reservas por Número de Dias (decrescente) ---");

        if (totalReservas == 0) {
            System.out.println("Nenhuma reserva cadastrada até o momento.");
            return;
        }

        // Selection sort decrescente
        for (int i = 0; i < totalReservas - 1; i++) {
            int indiceMaior = i;

            for (int j = i + 1; j < totalReservas; j++) {
                if (reservas[j].getNumeroDias() > reservas[indiceMaior].getNumeroDias()) {
                    indiceMaior = j;
                }
            }

            // Troca somente se necessário
            if (indiceMaior != i) {
                Reserva temp = reservas[i];
                reservas[i] = reservas[indiceMaior];
                reservas[indiceMaior] = temp;
            }
        }

        System.out.println("Reservas ordenadas com sucesso!");
        listarReservas();
    }

    // ===================== MÉTODOS AUXILIARES DE ENTRADA =====================
    // Desacoplamento: toda a leitura/validação de dados do teclado fica
    // isolada aqui, mantendo os métodos de regra de negócio mais limpos.

    private String lerTexto(String mensagem) {
        String texto;
        // do-while: repete a leitura enquanto o texto vier vazio
        do {
            System.out.print(mensagem);
            texto = scanner.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("Este campo não pode ficar em branco. Tente novamente.");
            }
        } while (texto.isEmpty());

        return texto;
    }

    private int lerInteiroValidado(String mensagem, int minimo) {
        int valor;

        while (true) {
            System.out.print(mensagem);
            try {
                valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor < minimo) {
                    System.out.println("O valor deve ser maior ou igual a " + minimo + ". Tente novamente.");
                    continue;
                }
                break; // valor válido, sai do laço
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }

        return valor;
    }

    private double lerDoubleValidado(String mensagem, double minimo) {
        double valor;

        while (true) {
            System.out.print(mensagem);
            try {
                valor = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                if (valor <= minimo) {
                    System.out.println("O valor deve ser maior que " + minimo + ". Tente novamente.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número (use ponto ou vírgula para decimais).");
            }
        }

        return valor;
    }
}
