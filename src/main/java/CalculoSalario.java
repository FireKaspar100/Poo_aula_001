import java.util.Scanner;

public class CalculoSalario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Colaborador colaborador;

        System.out.println("Cálculo de Salário Líquido");
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.println("Tipo de Colaborador:");
        System.out.println("1 - Prestador de Serviços");
        System.out.println("2 - Efetivo");
        System.out.print("Escolha: ");
        int tipo = sc.nextInt();

        if (tipo == 1) {
            System.out.print("Valor da hora (R$): ");
            double valorHora = sc.nextDouble();
            System.out.print("Horas trabalhadas: ");
            double horas = sc.nextDouble();
            colaborador = new Prestador(valorHora, horas);

        } else if (tipo == 2) {
            System.out.println("Cargo:");
            System.out.println("1 - Júnior");
            System.out.println("2 - Pleno");
            System.out.println("3 - Sênior");
            System.out.print("Escolha: ");
            int cargo = sc.nextInt();
            colaborador = new Efetivo(cargo);

        } else {
            System.out.println("Opção inválida.");
            sc.close();
            return;
        }

        colaborador.setNome(nome);

        System.out.print("Número de dependentes: ");
        colaborador.setDependentes(sc.nextInt());

        colaborador.calcularSalarioBruto();
        colaborador.calcularPrevidencia();
        colaborador.calcularImpostoRenda();

        System.out.println("\nFolha de Pagamento");
        System.out.println("Colaborador: " + colaborador.getNome());
        System.out.println("Dependentes: " + colaborador.getDependentes());
        System.out.printf("Salário Bruto: R$ %.2f%n", colaborador.getSalarioBruto());
        System.out.printf("Contribuição Previdenciária: R$ %.2f%n", colaborador.getPrevidencia());
        System.out.printf("Imposto de Renda: R$ %.2f%n", colaborador.getImpostoDeRenda());
        System.out.printf("Salário Líquido: R$ %.2f%n", colaborador.getSalarioLiquido());

        sc.close();
    }
}
