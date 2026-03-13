

public class Dados {
    public static void main(String[] args) {

        Veiculos veiculo1 = new Veiculos();
        veiculo1.setNome("Cauã");
        veiculo1.setPlaca("CBD-1234");

        veiculo1.adicionarCombustivel(50);
        veiculo1.consumirCombustivel(20);

        System.out.println(
                "Dono: " + veiculo1.getNome() +
                        " | Placa: " + veiculo1.getPlaca() +
                        " | Gasolina: " + veiculo1.getGasolina()
        );


    }
}
