/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author sebas
 */
public class Boleta extends Comprobante
{
    public Boleta(String numero, double subtotal, double adelanto) {
        super(numero, subtotal, adelanto);
    }
    
    @Override
    public void Generar() {
        System.out.println("Boleta generada: " + getNumero());
    }

    public void Emitir() {
        System.out.println("Boleta emitida: " + getNumero());
    }

    @Override
    public String GenerarDetalle() {
        String cad = "";
        cad = cad + "----- BOLETA ELECTRONICA -----\n";
        cad = cad + "N: " + getNumero() + "\n\n";
        cad = cad + VerDetalle();
        cad = cad + "\nSubtotal:      S/ " + getSubtotal() + "\n";
        cad = cad + "IGV (18%):     S/ " + getIgv() + "\n";
        cad = cad + "TOTAL:         S/ " + getTotal() + "\n";
        cad = cad + "Adelanto:     -S/ " + getAdelanto() + "\n";
        cad = cad + "SALDO A PAGAR: S/ " + getSaldoPagar() + "\n";
        return cad;
    }
}
