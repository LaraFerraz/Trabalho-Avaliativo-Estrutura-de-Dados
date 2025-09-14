package ProjetoFinal;

import java.util.Scanner;

public class GerenciadorClinica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FilaDeAtendimento fila = new FilaDeAtendimento();
        PilhaHistoricoAtendimentos historico = new PilhaHistoricoAtendimentos();

        while (true) {
            System.out.println("\n===================================================");
            System.out.println("1 - Adicionar novo paciente à fila");
            System.out.println("2 - Atender próximo paciente");
            System.out.println("3 - Exibir fila de atendimento");
            System.out.println("4 - Exibir histórico de atendimentos");
            System.out.println("5 - Sair");
            System.out.println("===================================================");
            System.out.print("Escolha uma opção: ");

            int opcao = lerInteiro(sc);

            if (opcao == 1) {
                System.out.print("Nome: ");
                String nome = sc.nextLine();

                System.out.print("Idade: ");
                int idade = lerInteiro(sc);

                System.out.print("Sintoma: ");
                String sintoma = sc.nextLine();

                Paciente p = new Paciente(nome, idade, sintoma);
                fila.adicionarPaciente(p);

            } else if (opcao == 2) {
                Paciente atendido = fila.atenderPaciente();
                if (atendido != null) {
                    historico.adicionarAoHistorico(atendido);
                }

            } else if (opcao == 3) {
                fila.mostrarFila();

            } else if (opcao == 4) {
                historico.mostrarHistorico();

            } else if (opcao == 5) {
                System.out.println("Encerrando o sistema...");
                break;

            } else {
                System.out.println("Opção inválida! Tente novamente.");
            }
        }

        sc.close();
    }

    private static int lerInteiro(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Entrada inválida! Digite um número inteiro: ");
            sc.nextLine();
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }
}


