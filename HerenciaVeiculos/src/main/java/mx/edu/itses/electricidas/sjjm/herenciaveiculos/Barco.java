package mx.edu.itses.electricidas.sjjm.herenciaveiculos;

public class Barco extends Acuaticos{
      
     public Barco(String nombreVeiculo , String nombreAcuatico ){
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
     
     
     public void prendeMotor(){
        System.out.println("el "+ super.getNombreVeiculo()+" "+super.getNombreAcuatico()+" Prende el motor");
    }
}
