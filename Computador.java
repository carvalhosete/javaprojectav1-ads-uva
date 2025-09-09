
public class Computador {

    //atributos
    private String marca;
    private String processador;
    private int memoriaRAM; //GB
    private int armazenamentoSSD;
    private double preco;

    //construtor default
    public Computador() {

    }

    //construtor com todos os parâmetros
    public Computador(String marca, String processador, int memoriaRAM, int armazenamentoSSD, double preco) {
        this.marca = marca;
        this.processador = processador;
        this.memoriaRAM = memoriaRAM;
        this.armazenamentoSSD = armazenamentoSSD;
        this.preco = preco;
    }

    //getters
    public String getMarca() {
        return marca;
    }

    public String getProcessador() {
        return processador;
    }

    public int getMemoriaRAM() {
        return memoriaRAM;
    }

    public int getArmazenamentoSSD() {
        return armazenamentoSSD;
    }

    public double getPreco() {
        return preco;
    }

    //setters
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setProcessador(String processador) {
        this.processador = processador;
    }

    public void setMemoriaRAM(int memoriaRAM) {
        this.memoriaRAM = memoriaRAM;
    }

    public void setArmazenamentoSSD(int armazenamentoSSD) {
        this.armazenamentoSSD = armazenamentoSSD;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    //metodo para imprimir
    public void imprimir() {
        System.out.println("Marca: " + this.marca);
        System.out.println("Processador: " + this.processador);
        System.out.println("Memória RAM: " + this.memoriaRAM + " GB");
        System.out.println("Armazenamento(SSD): " + this.armazenamentoSSD + " GB");
        System.out.println("Preço: R$ " + String.format("%.2f", this.preco));
    }
}
