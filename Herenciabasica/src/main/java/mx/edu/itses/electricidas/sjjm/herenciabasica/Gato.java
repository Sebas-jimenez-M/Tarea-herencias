
package mx.edu.itses.electricidas.sjjm.herenciabasica;


public class Gato extends Animal {
     private String raza;
    public Gato(String nombre,String raza){
    super (nombre);
    this.raza = raza;
    }
    
    
    @Override
    public void makeNoisi(){
        System.out.println("Miau Miau");}

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }
    
    public void ronroneos (){
        System.out.println(super.getNombre()+" Ronronea");
    }
}
