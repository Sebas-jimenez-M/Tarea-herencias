
package mx.edu.itses.electricidas.sjjm.herenciabasica;


public class Animal {
   private String nombre;

    public String getNombre() {
        return nombre;
    }

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
   public void makeNoisi(){
       System.out.println("Hace ruido:");
   }
   
}
