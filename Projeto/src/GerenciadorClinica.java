import java.util.Scanner;

public class GerenciadorClinica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        FilaDeAtendimento fila = new FilaDeAtendimento();
        PilhaHistoricoAtendimentos historico = new PilhaHistoricoAtendimentos();

        boolean rodando = true;

        while (rodando) {
            System.out.println("===================================================");
            System.out.println("1 - Adicionar novo paciente à fila");
            System.out.println("2 - Atender próximo paciente");
            System.out.println("3 - Exibir fila de atendimento");
            System.out.println("4 - Exibir histórico de atendimentos");
            System.out.println("5 - Sair");
            System.out.println("===================================================");
            System.out.print("Escolha uma opção: ");

            int opcao = 0;
            if (sc.hasNextInt()) {
                opcao = sc.nextInt();
                sc.nextLine(); // consumir quebra de linha
            } else {
                System.out.println("Opção inválida! Digite um número.");
                sc.nextLine(); // limpar entrada inválida
                continue;
            }

            if (opcao == 1) {
                System.out.print("Digite o nome do paciente: ");
                String nome = sc.nextLine();

                int idade = -1;
                while (idade < 0) {
                    System.out.print("Digite a idade do paciente: ");
                    if (sc.hasNextInt()) {
                        idade = sc.nextInt();
                        sc.nextLine();
                        if (idade < 0) {
                            System.out.println("Idade inválida!");
                        }
                    } else {
                        System.out.println("Entrada inválida! Digite um número inteiro.");
                        sc.nextLine();
                    }
                }

                System.out.print("Digite o sintoma do paciente: ");
                String sintoma = sc.nextLine();

                Paciente novoPaciente = new Paciente(nome, idade, sintoma);
                fila.adicionarPaciente(novoPaciente);

            } else if (opcao == 2) {
                if (!fila.estaVazia()) {
                    Paciente atendido = fila.atenderPaciente();
                    historico.adicionarAoHistorico(atendido);
                    System.out.println("Paciente atendido: " + atendido.exibirInfo());
                } else {
                    System.out.println("Nenhum paciente na fila.");
                }

            } else if (opcao == 3) {
                fila.mostrarFila();

            } else if (opcao == 4) {
                historico.mostrarHistorico();

            } else if (opcao == 5) {
                rodando = false;
                System.out.println("Saindo do sistema...");

            } else {
                System.out.println("Opção inválida! Escolha de 1 a 5.");
            }
        }

        sc.close();
    }
}
