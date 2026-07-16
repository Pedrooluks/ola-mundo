import java.util.Scanner;

public class CopaDoMundo {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {


            System.out.println(" O que deseja fazer ?");
            System.out.println(" 1 Cadastrar seleções ?");
            System.out.println(" 2 Castastrar jogadores ?");
            System.out.println(" 3 Listar: ");
            System.out.println(" 4 Sair ");
            System.out.print("opção : ");
            opcao = scanner.nextInt();

            String[] nomes2 = null;

            switch (opcao) {
                case 1:
                    System.out.println("quantas seleções vecê deseja cadastrar ?");
                    int numero = scanner.nextInt();
                    String[] nomes3 = new String[numero];
                    scanner.nextLine();
                    for (int i = 0; i < nomes3.length; i++) {
                        System.out.print((i + 1) + "º seleção: ");
                        nomes3[i] = scanner.nextLine();


                    }break;
                case 2:
                    System.out.println("quantos jogadores vecê deseja cadastrar ?");
                    int numero1 = scanner.nextInt();
                    String[] nomes1 = new String[numero1];
                    scanner.nextLine();
                    for (int i = 0; i < nomes1.length; i++) {
                        System.out.print((i + 1) + "º jogador: ");
                        nomes1[i] = scanner.nextLine();
                    }
                    break;
                case 3:
                    if (nomes2 == null) {
                        System.out.println("nenhuma seleção cadastrada.");
                    } else {
                        System.out.println("Seleçôes cadastradas : ");

                        for (int i = 0; i < nomes2.length; i++) {
                            System.out.println((i + 1) + "-" + nomes2[i]);
                        }
                    }
                    break;
                case 4:
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    System.out.println("Opção invalida");
            }
        }  while (opcao != 4) ;
            scanner.close();

        }

    }

