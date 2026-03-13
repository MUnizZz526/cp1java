package br.com.fiapride.main;
import br.com.fiapride.model.Veiculos;

public class Dados {
    public static void main(String[] args) {

        Veiculos veiculo1 = new Veiculos("Cauã","ABD-6548");

        veiculo1.adicionarCombustivel(50);
        veiculo1.consumirCombustivel(20);

        System.out.println(
                "Dono: " + veiculo1.getNome() +
                        " | Placa: " + veiculo1.getPlaca() +
                        " | Gasolina: " + veiculo1.getGasolina()
        );


    }
}
