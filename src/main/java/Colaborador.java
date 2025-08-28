public abstract class Colaborador {
    private String nome;
    private int dependentes;
    private double salarioBruto;
    private double previdencia;
    private double impostoDeRenda;

    // Getters e Setters
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }

    public void setDependentes(int dependentes) {
        this.dependentes = Math.max(0, dependentes);
    }
    public int getDependentes() {
        return dependentes;
    }

    public void setSalarioBruto(double valor) {
        this.salarioBruto = Math.max(0, valor);
    }
    public double getSalarioBruto() {
        return salarioBruto;
    }

    public double getPrevidencia() {
        return previdencia;
    }
    public double getImpostoDeRenda() {
        return impostoDeRenda;
    }
    public double getSalarioLiquido() {
        return salarioBruto - previdencia - impostoDeRenda;
    }

    // Métodos de cálculo de descontos
    public void calcularPrevidencia() {
        double base = Math.min(salarioBruto, 8157.41);
        double aliquota, deducao;

        if (base <= 1518) {
            aliquota = 0.075; deducao = 0;
        } else if (base <= 2793.88) {
            aliquota = 0.09; deducao = 22.77;
        } else if (base <= 4190.83) {
            aliquota = 0.12; deducao = 106.59;
        } else {
            aliquota = 0.14; deducao = 190.40;
        }
        previdencia = (base * aliquota) - deducao;
    }

    public void calcularImpostoRenda() {
        double descontoDependentes = dependentes * 182.16;
        double baseCalculo = salarioBruto - previdencia - descontoDependentes;

        double aliquota, deducao;
        if (baseCalculo <= 2259.20) {
            aliquota = 0; deducao = 0;
        } else if (baseCalculo <= 2826.65) {
            aliquota = 0.075; deducao = 182.16;
        } else if (baseCalculo <= 3751.05) {
            aliquota = 0.15; deducao = 394.16;
        } else if (baseCalculo <= 4664.68) {
            aliquota = 0.225; deducao = 675.49;
        } else {
            aliquota = 0.275; deducao = 908.73;
        }

        impostoDeRenda = (baseCalculo * aliquota) - deducao;
        if (impostoDeRenda < 0) impostoDeRenda = 0;
    }

    public abstract void calcularSalarioBruto();
}
