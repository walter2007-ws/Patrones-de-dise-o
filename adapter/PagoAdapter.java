/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;

/**
 *
 * @author Admin
 */
public class PagoAdapter implements Pago {
    private PagoEuro pagoEuro;

    public PagoAdapter(PagoEuro pagoEuro) {
        this.pagoEuro = pagoEuro;
    }

    @Override
    public void pagar(double monto, int op) {
        switch(op){
            case 1:
                double euros= monto*0.84;
                pagoEuro.PagarEuros(euros);
                break;
            case 2:
                double pesosColombianos= monto*3664.50;
                pagoEuro.PagarEuros(pesosColombianos);
                break;
            case 3:
                double reales= monto*5.18;
                pagoEuro.PagarEuros(reales);
                break;
            default:
                System.out.println("Gracias por usar nuestro sistema");
            
        }
        
    }
    
}
