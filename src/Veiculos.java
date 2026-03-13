

public class Veiculos {
    private String nome;
    private String placa;
    private  int gasolina;

    public void adicionarCombustivel(int valor) {
        if (valor > 0) {
            gasolina += valor;
        }
    }
    public void consumirCombustivel(int valor) {
        if (valor > 0 && gasolina >= valor) {
            gasolina -= valor;
            }
    }

    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome = nome;

    }
    public String getPlaca(){
        return this.placa;
    }
    public void setPlaca(String placa){
        this.placa = placa;
    }

    public int getGasolina() {
        return this.gasolina;
    }

    }


