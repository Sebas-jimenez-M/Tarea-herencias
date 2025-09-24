package mx.edu.itses.electricidas.sjjm.herenciaveiculos;

public class HerenciaVeiculos {

    public static void main(String[] args) {
   
        Veiculos v = new Veiculos("trasporte");
        
        v.trasportar();
        
        Barco b = new Barco("SS New ola","Barco");
        b.trasportar();
        b.prendeMotor();
        b.navegaEnelagua();
        
        System.out.println("_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _");
        
        Velero ve = new Velero("Kenwey","Velero");
        ve.navegaEnelagua();
        ve.trasportar();
        ve.isabela();
        
        System.out.println("_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _");
        
        Avionn a = new Avionn("Marry" , "avion");
        a.trasportar();
        a.vuela();
        a.bajartren();
        
        System.out.println("_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _");
        
        Elicoptero e = new Elicoptero("apache","Elicoptero");
        e.trasportar();
        e.vuela();
        e.henciendeelices();
    }
}
