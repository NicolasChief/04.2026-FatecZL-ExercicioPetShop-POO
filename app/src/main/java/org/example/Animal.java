package org.example;

public class Animal {

    private String nome;
    private String raca;
    private int idade;
    private double peso;
    private double altura;
    protected Doenca[] doencas = new Doenca[5];

    public void latir(){
        System.out.println("Au au...");
    }

}
