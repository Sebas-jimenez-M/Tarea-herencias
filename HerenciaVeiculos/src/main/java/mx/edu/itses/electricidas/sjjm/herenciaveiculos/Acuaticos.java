package mx.edu.itses.electricidas.sjjm.herenciaveiculos;

public class Acuaticos extends Veiculos {
    
    private String nombreAcuatico;
    
    public Acuaticos(String nombreVeiculo , String nombreAcuatico ){
    super (nombreVeiculo);
    this.nombreAcuatico = nombreAcuatico;
    }
    
    
    @Override
     public void trasportar (){
        System.out.println(" Trasporta en agua ");
    }

    public String getNombreAcuatico() {
        return nombreAcuatico;
    }

    public void setNombreAcuatico(String nombreAcuatico) {
        this.nombreAcuatico = nombreAcuatico;
    }
    
    
    
     public void navegaEnelagua(){
        System.out.println(super.getNombreVeiculo()+" Navega");
    }
}
