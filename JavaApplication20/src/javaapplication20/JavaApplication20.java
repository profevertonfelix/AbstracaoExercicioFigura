/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication20;

/**
 *
 * @author profe
 * Quadrado quadrado = new Quadrado("Laranja", 4.0);
Triangulo triangulo = new Triangulo("Azul", 5.0, 12.0);
Circulo circulo = new Circulo("Verde", 10.2);
Retangulo retangulo = new Retangulo("Rosa", 32.0, 12.0);
		
Calcule e imprima a àrea e todas as formas.
Usando os métodos exibir(), imprima todas as formas.
Utilizando os métodos set, altere os valores livremente de todas as formas, calcule e imprima as novas áreas e após, imprima todas utilizando os métodos exibir()
Altere a cor de todas as formas e imprima novamente todas as formas.

 */
public class JavaApplication20 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Quadrado quadrado = new Quadrado(4.0, 4.0, "Laranja");
        Triangulo triangulo = new Triangulo( 5.0, 12.0, "Azul");
        Circulo circulo = new Circulo( 10.2, "Verde");
        Retangulo retangulo = new Retangulo( 32.0, 12.0, "Rosa");
        
        quadrado.area();
        triangulo.area();
        circulo.area();
        retangulo.area();
        
        quadrado.exibir();
        triangulo.exibir();
        circulo.exibir();
        retangulo.exibir();
        
        quadrado.setLado1(2);
        quadrado.setLado2(2);
        
        triangulo.setBase(5);
        triangulo.setAltura(6);
        
        circulo.setRaio(5);
        
        retangulo.setLado1(5);
        retangulo.setLado2(10);
        
        quadrado.exibir();
        triangulo.exibir();
        circulo.exibir();
        retangulo.exibir();
        
        quadrado.setCor("preta");
        triangulo.setCor("preta");
        circulo.setCor("preta");
        retangulo.setCor("preta");
        
        quadrado.exibir();
        triangulo.exibir();
        circulo.exibir();
        retangulo.exibir();
    }
    
}
