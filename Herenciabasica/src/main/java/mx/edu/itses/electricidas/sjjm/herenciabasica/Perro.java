
package mx.edu.itses.electricidas.sjjm.herenciabasica;

public class Perro extends Animal{
    
    private String raza;
    public Perro(String nombre,String raza){
    super (nombre);
    this.raza = raza;
    }
    
    
    @Override
    public void makeNoisi(){
        System.out.println("bark bark bark");}

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }
    
    public void moverCola(){
        System.out.println(super.getNombre()+" Mueve la cola");
    }
    
}
