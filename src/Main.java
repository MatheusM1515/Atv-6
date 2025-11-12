import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Desenvolvedor[] desenvolvedores1 = new Desenvolvedor[100];
        Gerente[] gerentes1 = new Gerente[100];
        Estagiario[] estagiarios1 = new Estagiario[100];

        boolean repetir = true;

        while (repetir) {
            System.out.println("Deseja inserir um desenvolvedor ou gerente?\n1 - Desenvolvedor\n2 - Gerente\n3 - Ver desenvolvedores\n4 - Ver gerentes\n5 - Cadastrar Estagiário\n6 - Ver Estagiários\n7 - Encerrar");
            int cadast = sc.nextInt();

            sc.nextLine();

            switch (cadast) {
                case 1:
                    System.out.println("Digite o nome do desenvolvedor:  ");
                    String nomeD = sc.nextLine();

                    System.out.println("Digite o salário base dele: ");
                    double salarioD = sc.nextDouble();

                    Desenvolvedor desenvolvedor = new Desenvolvedor(nomeD, salarioD);

                    System.out.println("Quantos projetos ela já fez?");
                    int qtdProj = sc.nextInt();
                    desenvolvedor.setQuantidadeProjetos(qtdProj);

                    for (int x = 0; x < desenvolvedores1.length; x++) {
                        if (desenvolvedores1[x] == null) {
                            desenvolvedores1[x] = desenvolvedor;
                            break;
                        }
                    }
                    break;
                case 2:
                    System.out.println("Digite o nome do gerente:  ");
                    String nomeG = sc.nextLine();

                    System.out.println("Digite o salário base dele: ");
                    double salarioG = sc.nextDouble();

                    Gerente gerente = new Gerente(nomeG, salarioG);

                    System.out.println("De quanto é o bonus dele: ");
                    double bonusG = sc.nextDouble();

                    gerente.setBonus(bonusG);

                    for (int j = 0; j < gerentes1.length; j++) {
                        if (gerentes1[j] == null) {
                            gerentes1[j] = gerente;
                            break;
                        }
                    }
                    break;
                case 3:
                    for (int k = 0; k < desenvolvedores1.length; k++) {
                        if (desenvolvedores1[k] == null) {
                            break;
                        }
                        System.out.println("======== Desenvolvedor ========");
                        System.out.println("Nome : " + desenvolvedores1[k].getNome() + "\nSalário : " + desenvolvedores1[k].calcularSalario());
                    }
                    System.out.println();
                    break;
                case 4:
                    for (int i = 0; i < gerentes1.length; i++) {
                        if (gerentes1[i] == null) {
                            break;
                        }
                        System.out.println("======== Gerente ========");
                        System.out.println("Nome : " + gerentes1[i].getNome() + "\nSalário : " + gerentes1[i].calcularSalario());
                    }
                    System.out.println();
                    break;
                case 5:
                    System.out.println("Digite o nome do estagiário :");
                    String nomeE = sc.nextLine();

                    System.out.println("Digite o salário base dele :");
                    double salarioE = sc.nextDouble();

                    Estagiario estagiario = new Estagiario(nomeE, salarioE);

                    for (int p = 0; p < estagiarios1.length; p++) {
                        if (estagiarios1[p] == null) {
                            estagiarios1[p] = estagiario;
                            break;
                        }
                    }
                    break;
                case 6:
                    for (int m = 0; m < estagiarios1.length; m++) {
                        if (estagiarios1[m] == null) {
                            break;
                        }

                        System.out.println("======== Estagiário ========");
                        System.out.println("Nome : " + estagiarios1[m].getNome() + "\nSalário : " + estagiarios1[m].calcularSalario());
                    }
                    break;
                        case 7:
                            repetir = false;
                    }
            }

        }

    }
