/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author sebas
 */
public class Incidencia 
{
    private int codigo;
    private String descripcion;
    private double monto;

    public Incidencia(int codigo, String descripcion, double monto) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.monto = monto;
    }

    public String VerInfo() {
        return "\nCodigo:" + codigo +
                "\nDescripcion:" + descripcion +
                "\nMonto:" + monto;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}
