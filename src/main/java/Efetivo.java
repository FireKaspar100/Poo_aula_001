public class Efetivo extends Colaborador {
    private int cargo;
    private final double SALARIO_MINIMO = 1412.00;

    public Efetivo(int cargo) {
        this.cargo = cargo;
    }

    @Override
    public void calcularSalarioBruto() {
        double salario = 0;
        if (cargo == 1) {
            salario = 2 * SALARIO_MINIMO;
        } else if (cargo == 2) {
            salario = 4 * SALARIO_MINIMO;
        } else if (cargo == 3) {
            salario = 10 * SALARIO_MINIMO;
        }
        setSalarioBruto(salario);
    }
}
