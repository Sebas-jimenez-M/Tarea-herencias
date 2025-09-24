package mx.edu.itses.electricidas.sjjm.herenciaveiculos;

public class Avionn extends Aereo{
      
     public Avionn(String nombreVeiculo , String nombreAereo ){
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
     
     
     public void bajartren(){
        System.out.println("el "+ super.getNombreVeiculo()+" "+super.getNombreAereo()+" baja el tren de aterrisaje ");
    }
}
