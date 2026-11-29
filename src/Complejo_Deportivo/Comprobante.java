/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author sebas
 */
public abstract class Comprobante 
{
    protected String numero, ruc, razonSocial, detalle;
    protected double subtotal, igv, total, adelanto, saldoPagar;

    public Comprobante(String numero, double subtotal, double adelanto) {
        this.numero = numero;
        this.subtotal = subtotal;
        this.igv = subtotal * 0.18;
        this.total = subtotal + this.igv;
        this.adelanto = adelanto;
        this.saldoPagar = this.total - adelanto;
        this.detalle = "";
    }

    public void AgregarDetalle(String concepto, int cantidad, double precioUnitario) {
        double importe = cantidad * precioUnitario;
        detalle = detalle + concepto + " x" + cantidad +
                " S/ " + precioUnitario + " = S/ " + importe + "\n";
    }

    public String VerDetalle() {
        return detalle;
    }

    public abstract void Generar();
    public abstract String GenerarDetalle();

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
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

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getIgv() {
        return igv;
    }

    public void setIgv(double igv) {
        this.igv = igv;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public double getAdelanto() {
        return adelanto;
    }

    public void setAdelanto(double adelanto) {
        this.adelanto = adelanto;
    }

    public double getSaldoPagar() {
        return saldoPagar;
    }

    public void setSaldoPagar(double saldoPagar) {
        this.saldoPagar = saldoPagar;
    }
}
