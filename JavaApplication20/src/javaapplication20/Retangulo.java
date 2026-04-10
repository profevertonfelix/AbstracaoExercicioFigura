/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication20;

/**
 *
 * @author profe
 */
public class Retangulo extends Figura{
    private double lado1;
    private double lado2;

    public Retangulo(double lado1, double lado2, String cor) {
        super(cor);
        this.lado1 = lado1;
        this.lado2 = lado2;
    }

    public double getLado1() {
        return lado1;
    }

    public void setLado1(double lado1) {
        this.lado1 = lado1;
    }

    public double getLado2() {
        return lado2;
    }

    public void setLado2(double lado2) {
        this.lado2 = lado2;
    }
        
    @Override
    public void exibir() {
        System.out.println("Lado1: "+lado1);
        System.out.println("Lado2: "+lado2);
        System.out.println("Cor: "+getCor());
    }

    @Override
    public void area() {
        System.out.println("área do retangulo: "+(lado1*lado2));
    }
    
}
