public class Veiculo {
    private String marca;
    private String modelo;

    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void descricao() {
        System.out.println("Veículo: " + marca + " " + modelo);
    }

    @Override
    public String toString() {
        return "Veiculo{" + "marca='" + marca + '\'' + ", modelo='" + modelo + '\'' + '}';
    }
}

public class Carro extends Veiculo {
    private int portas;

    public Carro(String marca, String modelo, int portas) {
        super(marca, modelo);
        this.portas = portas;
    }

    @Override
    public void descricao() {
        System.out.println("Carro: " + super.toString() + ", Portas: " + portas);
    }

    @Override
    public String toString() {
        return "Carro{" + "marca='" + super.toString() + '\'' + ", portas=" + portas + '}';
    }
}

public class Caminhao extends Veiculo {
    private double capacidadeTon;

    public Caminhao(String marca, String modelo, double capacidadeTon) {
        super(marca, modelo);
        this.capacidadeTon = capacidadeTon;
    }

    @Override
    public void descricao() {
        System.out.println("Caminhão: " + super.toString() + ", Capacidade (Toneladas): " + capacidadeTon);
    }

    @Override
    public String toString() {
        return "Caminhao{" + "marca='" + super.toString() + '\'' + ", capacidadeTon=" + capacidadeTon + '}';
    }
}
