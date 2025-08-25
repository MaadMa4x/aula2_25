public class Main {
    public static void main(String[] args) {
        Veiculo veiculo1 = new Carro("Ford", "Fiesta", 4);
        Veiculo veiculo2 = new Caminhao("Mercedes", "Actros", 20);

        // Exibe as descrições polimorficamente
        veiculo1.descricao();
        veiculo2.descricao();

        // Testando o método toString() sobrescrito
        System.out.println(veiculo1);
        System.out.println(veiculo2);
    }
}

