package bank;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Banco.mostrarCabecalho();
        Banco.mostrarHora();

        Banco cli1 = criarCliente1();
        Banco cli2 = criarCliente2();

        Banco cliente = autenticar(cli1, cli2);
        
        if (cliente == null) {
            System.out.println("Conta bloqueada!");
            return;
        }

        int op;

        do {
            cliente.mostrar();

            System.out.print("Escolha: ");
            op = sc.nextInt();

            switch (op) {

                case 1:
                    cliente.levantar();
                    break;

                case 2:
                    cliente.Deposito();
                    break;

                case 3:
                    cliente.Consultar();
                    break;

                case 4:
                    cliente.VerUsuario();
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }

        } while (op != 0);
    }

    // ================= CRIAR CLIENTES =================
    static Banco criarCliente1() {
        Banco cli = new Banco();
        cli.setnome("Evanilson Luciano Evanny");
        cli.setnumero(1237637747950001L);
        cli.setiban(55000007865897L);
        cli.setsaldo(30000);
        
        return cli;
    }

    static Banco criarCliente2() {
        Banco cli = new Banco();
        cli.setnome("Laury");
        cli.setsaldo(70000);
        cli.setnumero(32978656670001L);
        cli.setiban(55000007865897L);
        return cli;
    }
    static Banco  autenticar(Banco c1, Banco c2) {

    int cod;
    int tenta = 3;

    do {

        System.out.print("O CÓDIGO PESSOAL POR FAVOR: ");
        cod = sc.nextInt();

        System.out.println("PROCESSANDO...");

        if (cod == 1235) {
            return c1;
        }

        if (cod == 2323) {
            return c2;
        }

        tenta--;

        System.out.println("PIN incorreto!");
        System.out.println();
        System.out.println("             Tentativas Restantes: " + tenta);
        System.out.println();

    } while (tenta > 0);
        return null;
}
}