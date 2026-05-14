package org.example;

public class Main {

    public static void main(String[] args) {

        Dono d = new Dono();
        Animal a = new Animal();
        Veterinario v = new Veterinario();
        Doenca x = new Doenca();
        
        d.animal[1] = a;
        a.doencas[1] = x;

    }

}
