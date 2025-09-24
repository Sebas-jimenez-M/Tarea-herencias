
package mx.edu.itses.electricidas.sjjm.herenciaveiculos;


public class Veiculos {
    private String nombreVeiculo;

    public String getNombreVeiculo() {
        return nombreVeiculo;
    }

    public void setNombreVeiculo(String nombreVeiculo) {
        this.nombreVeiculo = nombreVeiculo;
    }

    public Veiculos(String nombreVeiculo) {
        this.nombreVeiculo = nombreVeiculo;
    }
    
    public void trasportar (){
        System.out.println("Trasporte generico ");
    }
}
