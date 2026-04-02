import java.util.Scanner;
public class Banco {
    String nome;
    int ContaCorrente, Agencia;
    double Saldo;

public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
double Saldo = 40000.0;
    System.out.println("Digite seu nome");
    String nome = scan.nextLine(); // Lê uma linha inteira (até espaço ou Enter)

    System.out.println("Digite o número da sua conta");
    int ContaCorrente = scan.nextInt();

    System.out.println("Digite número da sua agência");
    int Agencia = scan.nextInt();
    System.out.println("-----Dados do Cliente-----");
System.out.println("Sr(a): "+nome);
System.out.println("Número da conta corrente: "+ ContaCorrente);    
System.out.println("Número de agência Bancária: "+ Agencia);
System.out.println("Valor do saldo atual é de R$: "+ Saldo);

}
    
}
