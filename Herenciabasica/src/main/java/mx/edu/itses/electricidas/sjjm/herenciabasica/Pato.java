
package mx.edu.itses.electricidas.sjjm.herenciabasica;


public class Pato extends Animal{
    
    private String raza;
    public Pato(String nombre,String raza){
    super (nombre);
    this.raza = raza;
    }
    
    
    @Override
    public void makeNoisi(){
        System.out.println("Cuak cuak");}

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }
    
    public void comerMigas(){
        System.out.println(super.getNombre()+" Come migas de pan");
    }
    
}
