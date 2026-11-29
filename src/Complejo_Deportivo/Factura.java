/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author sebas
 */
public class Factura extends Comprobante
{
    private String ruc;
    private String razonSocial;
    
    public Factura(String numero, double subtotal, double adelanto, String ruc, String razonSocial) {
        super(numero, subtotal, adelanto);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    @Override
    public void Generar() {
        System.out.println("Factura generada: " + getNumero());
    }

    public void Emitir() {
        System.out.println("Factura emitida: " + getNumero());
    }

    @Override
    public String GenerarDetalle() {
        String cad = "";
        cad = cad + "===== FACTURA ELECTRONICA =====\n";
        cad = cad + "N: " + getNumero() + "\n";
        cad = cad + "RUC: " + getRuc() + "\n";
        cad = cad + "Razon Social: " + getRazonSocial() + "\n\n";
        cad = cad + VerDetalle();
        cad = cad + "\nSubtotal:      S/ " + getSubtotal() + "\n";
        cad = cad + "IGV (18%):     S/ " + getIgv() + "\n";
        cad = cad + "TOTAL:         S/ " + getTotal() + "\n";
        cad = cad + "Adelanto:     -S/ " + getAdelanto() + "\n";
        cad = cad + "SALDO A PAGAR: S/ " + getSaldoPagar() + "\n";
        return cad;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }
}
