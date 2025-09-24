/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidas.sjjm.herenciabasica;

/**
 *
 * @author sebai
 */
public class Herenciabasica {

    public static void main(String[] args) {
        System.out.println("Herencia 1");
        Animal a = new Animal("criatura extraña");
        
        a.makeNoisi();
        Perro p = new Perro("Firulais","Callejero");
        p.makeNoisi();
        p.moverCola();
        
        Gato g = new Gato("michi","Persa");
        g.makeNoisi();
        g.ronroneos();
        
        Pato pa =  new Pato ("Lucas","Pequin");
        pa.makeNoisi();
        pa.comerMigas();
        
        Murcilago m = new Murcilago("Batmite","Fruta");
        m.makeNoisi();
        m.dormir();
        
        
        
    }
}
