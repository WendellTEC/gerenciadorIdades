package com.uteis;

import java.util.ArrayList;

public class GerenciadorIdades{
    private ArrayList<Integer> idades;

    public GerenciadorIdades() {
        this.idades = new ArrayList<Integer>();
    }

    public void addIdade(int idade) {
        idades.add(idade);
    }

    public ArrayList<Integer> getIdades() {
        if (idades.size() == 0) {
            System.out.println("Error, lista sem argumentos!");
            return idades;
        } else {
            ArrayList<Integer> copia = new ArrayList<>(idades);
            return copia;
        }
    }

    public double getMedia() {
        if (idades.size() == 0) {
            System.out.println("Error, lista sem argumentos!");
            return 0;
        } else {
            int sum = 0;
            for (int i : idades) {
                sum += i;
            }
            return (double) sum / idades.size();
        }
    }

    public int getMaior() {
        if (idades.size() == 0) {
            System.out.println("Error, lista sem argumentos!");
            return 0;
        }else {
            int maior = idades.get(0);
            for (int i : idades) {
                if (i > maior) {
                    maior = i;
                }
            }
            return maior;
        }
    }

}