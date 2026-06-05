import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static final double SALARIO_BASE = 2000.0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Colaborador> colaboradores = new ArrayList<>();

        int opcao;

        do {

            System.out.println("\n=== FOLHA DE PAGAMENTO ===");
            System.out.println("1 - Cadastrar colaborador");
            System.out.println("2 - Listar colaboradores");
            System.out.println("3 - Exibir salários");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    cadastrarColaborador(sc, colaboradores);
                    break;

                case 2:
                    listarColaboradores(colaboradores);
                    break;

                case 3:
                    exibirSalarios(colaboradores);
                    break;

                case 4:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 4);

        sc.close();
    }

    public static void cadastrarColaborador(Scanner sc, ArrayList<Colaborador> colaboradores) {

        System.out.print("Registro: ");
        int registroColaborador = sc.nextInt();
        if (registroColaborador < 1) {
            System.out.println("Registro deve ser um número positivo.");
            return;
        }else if (registroExiste(colaboradores, registroColaborador)) {
            System.out.println("Registro já existe. Tente outro.");
            return;

        }

        sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.println("Tipo:");
        System.out.println("1 - Padrão");
        System.out.println("2 - Comissionado");
        System.out.println("3 - Produção");
        System.out.print("Escolha: ");
        int tipo = sc.nextInt();

        Colaborador colaborador = new Colaborador(registroColaborador, nome, tipo);

        if (tipo == 2) {

            System.out.print("Valor das vendas: ");
            colaborador.setVendas(sc.nextDouble());

            System.out.print("Percentual da comissão: ");
            colaborador.setPercentualComissao(sc.nextDouble());

        } else if (tipo == 3) {

            System.out.print("Quantidade produzida: ");
            colaborador.setQuantidadeProduzida(sc.nextInt());

            System.out.print("Valor por peça: ");
            colaborador.setValorPorPeca(sc.nextDouble());
        }

        colaboradores.add(colaborador);

        System.out.println("Colaborador cadastrado!");
    }

    public static void listarColaboradores(ArrayList<Colaborador> colaboradores) {

        if (colaboradores.isEmpty()) {
            System.out.println("Nenhum colaborador cadastrado.");
            return;
        }

        for (Colaborador c : colaboradores) {

            System.out.println("------------------------");
            System.out.println("Registro: " + c.getRegistro());
            System.out.println("Nome: " + c.getNome());
            System.out.println("Tipo: " + c.getTipo());
        }
    }

    public static boolean registroExiste(ArrayList<Colaborador> colaboradores, int registro) {

        for (Colaborador c : colaboradores) {
            if (c.getRegistro() == registro) {
                return true;
            }
        }

        return false;
    }

    public static void exibirSalarios(ArrayList<Colaborador> colaboradores) {

        if (colaboradores.isEmpty()) {
            System.out.println("Nenhum colaborador cadastrado.");
            return;
        }

        for (Colaborador c : colaboradores) {

            double salario = SALARIO_BASE;

            if (c.getTipo() == 2) {

                salario += c.getVendas() *
                        (c.getPercentualComissao() / 100);

            } else if (c.getTipo() == 3) {

                salario += c.getQuantidadeProduzida() *
                        c.getValorPorPeca();
            }

            System.out.println("------------------------");
            System.out.println("Nome: " + c.getNome());
            System.out.printf("Salário Final: R$ %.2f%n", salario);
        }
    }
}