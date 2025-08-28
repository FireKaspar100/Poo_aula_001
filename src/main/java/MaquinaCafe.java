public class MaquinaCafe {
    public static void main(String[] args) {

        System.out.println("Máquina de Café");

        Ingredientes cafe = new Ingredientes();
        cafe.setQtdMaxima(100);
        cafe.repor(80);
        System.out.println("Total de Café = " + cafe.getTotal());

        var acucar = new Ingredientes();
        acucar.setQtdMaxima(50);
        acucar.repor(30);
        System.out.println("Total de Açúcar = " + acucar.getTotal());
    }
}
