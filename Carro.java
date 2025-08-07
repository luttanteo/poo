package br.senac.sp.poo.carros;

public class Carro {
    // atributos
    public String chassi;
    public String modelo;
    public String marca;
    private int tamanhoTanque = 50;
    private int qtdCombustivel;

    // métodos;
    public void buzinar() {
        System.out.println("Bi, bi!");
    }

    public void acelerar() {
        System.out.println("O carro " + this.marca + " - " + this.modelo + " está:");
        if (this.qtdCombustivel > 0){
            System.out.println("Acelerando...");
            qtdCombustivel--;
        } else {
            System.out.println("Com tanque vazio: " + this.qtdCombustivel);
        }
    }

    public void frear() {
        System.out.println("Freando...");
    }

    public void abastecer(int litros) {
        if(qtdCombustivel + litros > tamanhoTanque) {
            System.out.println("Não cabe no tanque!");
        } else {
            qtdCombustivel += litros;
        }
    }
}
