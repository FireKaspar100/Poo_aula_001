public class Ingredientes {
    private int quantidade;
    private int quantidadeMaxima;

    public void repor(int valor){
        quantidade = quantidade + valor;
    }

    public void consumir(int valor){
        quantidade = quantidade - valor;
    }

    public void setQtdMaxima(int valor){
        quantidadeMaxima = valor;
    }

    public int getTotal(){
        return quantidade;
    }
}
