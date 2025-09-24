package mx.edu.itses.electricidas.sjjm.herenciaveiculos;

public class Elicoptero extends Aereo{
      
     public Elicoptero(String nombreVeiculo , String nombreAereo ){
    super (nombreVeiculo,nombreAereo);
   
    }
     
     @Override
     public void trasportar (){
        System.out.println(" Trasporta en el Aire ");
    }
     
     @Override
       public void vuela(){
        System.out.println(super.getNombreVeiculo()+" vuela");
    }
     
     
     public void henciendeelices(){
        System.out.println("el "+ super.getNombreVeiculo()+" "+super.getNombreAereo()+" enciende elices ");
    }
}