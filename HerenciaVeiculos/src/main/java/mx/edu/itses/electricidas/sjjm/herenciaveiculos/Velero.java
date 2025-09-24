package mx.edu.itses.electricidas.sjjm.herenciaveiculos;


public class Velero extends Acuaticos{
      
     public Velero(String nombreVeiculo , String nombreAcuatico ){
    super (nombreVeiculo,nombreAcuatico);
   
    }
     
     @Override
     public void trasportar (){
        System.out.println(" Trasporta en agua ");
    }
     
     @Override
     public void navegaEnelagua(){
        System.out.println(super.getNombreVeiculo()+" Navega");
    }
     
     
     public void isabela(){
        System.out.println("el "+ super.getNombreVeiculo()+" "+super.getNombreAcuatico()+" isa la bela ");
    }
}
