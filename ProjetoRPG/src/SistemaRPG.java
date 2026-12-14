import java.util.Scanner;

public class SistemaRPG {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Arena arena = new Arena();
        int opcao;

        do {
            System.out.println("\n===== ARENA RPG =====");
            System.out.println("1 - Cadastrar personagem");
            System.out.println("2 - Listar personagens na arena");
            System.out.println("3 - Buscar personagem pelo nome");
            System.out.println("4 - Atacar");
            System.out.println("5 - Relatório da batalha");
            System.out.println("6 - Usar poção de cura (+30 vida)");
            System.out.println("7 - Batalha automática (até sobrar 1 campeão)");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Classe (1-Guerreiro, 2-Mago, 3-Arqueiro, 4-Bárbaro): ");
                    int tipoClasse = entrada.nextInt();
                    entrada.nextLine();

                    if (tipoClasse < 1 || tipoClasse > 4) {
                        System.out.println("Classe inválida.");
                        break;
                    }

                    System.out.print("Nome: ");
                    String nome = entrada.nextLine();

                    System.out.print("Nível (1 a 10): ");
                    int nivel = entrada.nextInt();
                    entrada.nextLine();

                    if (nivel < 1 || nivel > 10) {
                        System.out.println("Nível fora da escala (1 a 10).");
                        break;
                    }

                    String nomeAtributo = (tipoClasse == 1) ? "Força" :
                                          (tipoClasse == 2) ? "Poder mágico" :
                                          (tipoClasse == 3) ? "Precisão" : "Fúria";

                    System.out.print(nomeAtributo + " (1 a 10): ");
                    int valorAtributo = entrada.nextInt();
                    entrada.nextLine();

                    if (valorAtributo < 1 || valorAtributo > 10) {
                        System.out.println(nomeAtributo + " fora da escala (1 a 10).");
                        break;
                    }

                    if (tipoClasse == 1) arena.cadastrar(new Guerreiro(nome, nivel, valorAtributo));
                    else if (tipoClasse == 2) arena.cadastrar(new Mago(nome, nivel, valorAtributo));
                    else if (tipoClasse == 3) arena.cadastrar(new Arqueiro(nome, nivel, valorAtributo));
                    else arena.cadastrar(new Barbaro(nome, nivel, valorAtributo));
                    break;

                case 2:
                    arena.listar();
                    break;

                case 3:
                    System.out.print("Nome do personagem: ");
                    arena.exibirBusca(entrada.nextLine());
                    break;

                case 4:
                    System.out.print("Atacante: ");
                    String atacante = entrada.nextLine();
                    System.out.print("Alvo: ");
                    String alvo = entrada.nextLine();
                    arena.atacar(atacante, alvo);
                    break;

                case 5:
                    arena.relatorio();
                    break;

                case 6:
                    System.out.print("Personagem que vai beber a poção: ");
                    arena.usarPocao(entrada.nextLine());
                    break;

                case 7:
                    arena.batalhaAutomatica();
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        entrada.close();
    }
}