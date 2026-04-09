package com.example.calculadoraimc;

import androidx.annotation.NonNull;

import java.io.Serializable;

public class Pessoa implements Serializable {
    private String nome;
    private int idade;
    private double peso;
    private double altura;

    public Pessoa(String nome, int idade, double peso, double altura) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
    }

    public Pessoa() {
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getPeso() {
        return peso;
    }

    public double getAltura() {
        return altura;
    }

    public double CalculaIMC(){
        return this.peso/(this.altura*this.altura);
    }

    @NonNull
    @Override
    public String toString() {
        return super.toString();
    }
}
