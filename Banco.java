package bank;

import java.util.Scanner;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class Banco {

    Scanner V = new Scanner(System.in);
    double valoDep;
    int repet;
    int valorLev;

    public String nome;
    public long numero;
    public double saldo;
    public long iban;

    // ================= CABEÇALHO =================
    static void mostrarCabecalho() {
        System.out.println("====================================");
        System.out.println("   BEM-VINDO AO MULTICAIXA (ATM)   ");
        System.out.println("====================================\n");
    }

    // ================= HORA =================
    static void mostrarHora() {
        ZoneId angola = ZoneId.of("Africa/Luanda");
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm:ss");

        LocalTime hora = LocalTime.now(angola);
        System.out.println("                            "+ hora.format(formato) + "\n");
    }

    public void mostrar() {
        System.out.println();
        System.out.println("====================================");
        System.out.println("MENU:");
        System.out.println("1)-Levantamento");
        System.out.println("2)-Deposito");
        System.out.println("3)-Consultar");
        System.out.println("4)-Ver Dados do usuário");
        System.out.println("5)-Movimentações da conta");
        System.out.println("0)-Sair");
        System.out.println("====================================");
    }

    // ================= GET / SET =================
    public void setnome(String nome) {
        this.nome = nome;
    }

    public String getnome() {
        return nome;
    }

    public void setnumero(long numero) {
        this.numero = numero;
    }

    public long getnumero() {
        return numero;
    }

    public void setsaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getsaldo() {
        return saldo;
    }

    public void setiban(long iban) {
        this.iban = iban;
    }

    public long getiban() {
        return iban;
    }

    // ================= LEVANTAR =================
    public void levantar() {
        do {
            System.out.println("====================================");
            System.out.println("            LEVANTAMENTO            ");
            System.out.println("====================================");

            System.out.println("1)-1000.00              2)-2000.00      ");
            System.out.println();
            System.out.println("3)-5000.00              4)-10000.00     ");
            System.out.println();
            System.out.println("5)-20000.00             6)-50000.00     ");
            System.out.println();
            System.out.println("         7)-Outro valor             ");
            System.out.print("SELECIONE UMA DAS OPÇÕES:");
            int valeVanta = V.nextInt();

            switch (valeVanta) {

                case 1:
                    if (saldo >= 1000) {
                        saldo -= 1000;
                        System.out.println("Levantamento Bem Sucedido!");
                    } else System.out.println("Saldo insuficiente");
                    break;

                case 2:
                    if (saldo >= 2000) {
                        saldo -= 2000;
                        System.out.println("Levantamento Bem Sucedido");
                    } else System.out.println("Saldo insuficiente");
                    break;

                case 3:
                    if (saldo >= 5000) {
                        saldo -= 5000;
                        System.out.println("Levantamento Bem Sucedido");
                    } else System.out.println("Saldo insuficiente");
                    break;

                case 4:
                    if (saldo >= 10000) {
                        saldo -= 10000;
                        System.out.println("Levant");
                    } else System.out.println("Saldo insuficiente");
                    break;

                case 5:
                    if (saldo >= 20000) {
                        saldo -= 20000;
                        System.out.println("Sucesso");
                    } else System.out.println("Saldo insuficiente");
                    break;

                case 6:
                    if (saldo >= 50000) {
                        saldo -= 50000;
                        System.out.println("Sucesso");
                    } else System.out.println("Saldo insuficiente");
                    break;

                case 7:
                    System.out.print("Valor: ");
                    valorLev = V.nextInt();
                    if (valorLev <= saldo) {
                        saldo -= valorLev;
                        System.out.println("Sucesso");
                    } else System.out.println("Saldo insuficiente");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
            System.out.println();
            System.out.println("1-Continuar | 0-Sair");
            repet = V.nextInt();

        } while (repet == 1);
    }

    // ================= DEPÓSITO =================
    public void Deposito() {
        System.out.println("====================================");
        System.out.println("              TELA DE DEPÓSITO             ");
        System.out.println("====================================");
        System.out.print("Valor que desejas Depositar: ");
        valoDep = V.nextDouble();

        if (valoDep > 0) {
            saldo += valoDep;
            System.out.println("Depósito feito");
        } else {
            System.out.println("Erro");
        }
    }

    // ================= CONSULTAR =================
    public void Consultar() {
        System.out.println("====================================");
        System.out.println("           TELA DE CONSULTA         ");
        System.out.println("====================================");
        System.out.println("Saldo: " + saldo );
        System.out.println();
        System.out.println("Saldo Contablistico:"+saldo);
    
    }

    // ================= USUÁRIO =================
    public void VerUsuario() {
        System.out.println("====================================");
        System.out.println("   TELA DE INFORMAÇÃO DO CLIÊNTE    ");
        System.out.println("====================================");
        System.out.println("Nome: " + nome);
        System.out.println("Conta: " + numero);
        System.out.println("Saldo: " + saldo+"\nIban:"+iban);
    }
}