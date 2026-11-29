/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author sebas
 */
public class ServicioAdicional 
{
    private int codigo;
    private String nombre;
    private double precioUnitario;
    private int stock;

    public ServicioAdicional(int codigo, String nombre, double precioUnitario, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.stock = stock;
    }

    public boolean hayStock(int cantidad) { 
        return stock >= cantidad; 
    }
    
    public void descontarStock(int cantidad) { 
        this.stock -= cantidad; 
    }
    
    public void reponerStock(int cantidad) { 
        this.stock += cantidad; 
    }
        
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String VerInfo() {
        return "Codigo: " + codigo + 
                "\nNombre: " + nombre + 
                "\nPrecio Unitario: " + precioUnitario +
                "\nStock: " + stock;
    }
}
