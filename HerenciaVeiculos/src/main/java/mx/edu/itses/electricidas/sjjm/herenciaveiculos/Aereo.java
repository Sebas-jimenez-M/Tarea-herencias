
package mx.edu.itses.electricidas.sjjm.herenciaveiculos;

public class Aereo extends Veiculos {
    
    private String nombreAereo;
    
    public Aereo(String nombreVeiculo , String nombreAereo ){
    super (nombreVeiculo);
    this.nombreAereo = nombreAereo;
    }
    
    
    @Override
     public void trasportar (){
        System.out.println(" Trasporta en el aire ");
    }

    public String getNombreAereo() {
        return nombreAereo;
    }

    public void setNombreAereo(String nombreAereo) {
        this.nombreAereo = nombreAereo;
    }

   
    
    
    
     public void vuela(){
        System.out.println(super.getNombreVeiculo()+" vuela");
    }
}

