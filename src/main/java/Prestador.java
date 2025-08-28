public class Prestador extends Colaborador {
    private double valorHora;
    private double horas;

    public Prestador(double valorHora, double horas) {
        this.valorHora = valorHora;
        this.horas = horas;
    }

    @Override
    public void calcularSalarioBruto() {
        setSalarioBruto(valorHora * horas);
    }
}
