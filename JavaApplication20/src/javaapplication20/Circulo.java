/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication20;

/**
 *
 * @author profe
 */
public class Circulo extends Figura{
    private double raio;

    public Circulo(double raio, String cor) {
        super(cor);
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    
        
    @Override
    public void exibir() {
        System.out.println("Raio: "+raio);
        System.out.println("Cor: "+getCor());
    }

    @Override
    public void area() {
        System.out.println("área do circulo: "+(Math.PI*(raio*raio)));
    }
    
}
