package br.senac.sp.poo.carros;

public class TestaCarro {
    public static void main(String[] args) {
        // isso instancia (cria) um carro
        Carro carro1 = new Carro();
        carro1.modelo = "Uno";
        carro1.marca = "Fiat";
        //carro1.tamanhoTanque = 50;
        //carro1.qtdCombustivel = 10;
        carro1.buzinar();
        carro1.acelerar();
        carro1.frear();

        Carro carro2 = new Carro();
        carro2.modelo = "Fusca";
        carro2.marca = "VW";
        carro2.acelerar();
    }
}
