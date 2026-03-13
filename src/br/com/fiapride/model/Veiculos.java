package br.com.fiapride.model;

public class Veiculos {
    private String nome;
    private String placa;
    private  int gasolina;

   public Veiculos(String nome,String placa){
       this.setNome(nome);
       this.setPlaca(placa);
   }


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
    private void setNome(String nome){
        this.nome = nome;

    }
    public String getPlaca(){
        return this.placa;
    }
    private void setPlaca(String placa){
        this.placa = placa;
    }

    public int getGasolina() {
        return this.gasolina;
    }

    }


