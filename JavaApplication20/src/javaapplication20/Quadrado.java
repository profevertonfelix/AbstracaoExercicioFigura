/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication20;

/**
 *
 * @author profe
 */
public class Quadrado extends Retangulo{
    
    public Quadrado(double lado1, double lado2, String cor) {
        super(lado1, lado2, cor);
    }
    @Override
    public void exibir() {
        System.out.println("Lado1: "+getLado1());
        System.out.println("Lado2: "+getLado2());
        System.out.println("Cor: "+getCor());
    }

    @Override
    public void area() {
        System.out.println("área do quadrado: "+(getLado1()*getLado2()));
    }
    
    public String toString(){
        String retorno = "";
        retorno+="\nlado 1= "+getLado1();
        retorno+="\ncor = "+getCor();
        return retorno;
    }
    public String toString2(){
        return "Lado 1: "+getLado1()+" \nCor: "+getCor();
    }
    
    
}
