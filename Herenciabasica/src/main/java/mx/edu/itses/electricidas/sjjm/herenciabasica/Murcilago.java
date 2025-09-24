/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidas.sjjm.herenciabasica;

public class Murcilago extends Animal{
    private String raza;
    public Murcilago(String nombre,String raza){
    super (nombre);
    this.raza = raza;
    }
    
    
    @Override
    public void makeNoisi(){
        System.out.println("ggggggggi ");}

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }
    
    public void dormir(){
        System.out.println(super.getNombre()+" durme boca abajo");
    } 
}
