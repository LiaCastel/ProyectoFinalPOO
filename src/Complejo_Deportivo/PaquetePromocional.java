/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author sebas
 */
public class PaquetePromocional 
{
    private int codigo;
    private String nombre;
    private ServicioAdicional[] servicios; // Composición
    private int contServ;
    private double precioPromocional;

    public PaquetePromocional(int codigo, String nombre, double precioPromocional) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioPromocional = precioPromocional;
        this.servicios = new ServicioAdicional[10];
        this.contServ = 0;
    }

    public void agregarServicio(ServicioAdicional ref) 
    {
        if (contServ < servicios.length) 
        {
            servicios[contServ]=ref;
            contServ++;
        }
        else
        {
            System.out.println("Error, no hay espacio");
        }
    }
    
    public void quitarServicio(int codigo)
    {
        for (int i=0; i<contServ; i++)
        {
            if (servicios[i].getCodigo()== codigo)
            {
                for (int j=i; j<contServ-1; j++)
                {
                    servicios[j]=servicios[j+1];
                }
                servicios[contServ-1]=null;
                contServ--;
            }
        }
    }
    
    public double calcularPrecio() {
        return precioPromocional;
    }

    public String VerInfo() {
        return "Codigo: " + codigo + 
                "\nNombre: " + nombre + 
                "\nServicios: " + contServ + 
                "\nPrecio promocional: " + precioPromocional;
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

    public ServicioAdicional[] getServicios() {
        return servicios;
    }

    public void setServicios(ServicioAdicional[] servicios) {
        this.servicios = servicios;
    }

    public int getContServ() {
        return contServ;
    }

    public void setContServ(int contServ) {
        this.contServ = contServ;
    }

    public double getPrecioPromocional() {
        return precioPromocional;
    }

    public void setPrecioPromocional(double precioPromocional) {
        this.precioPromocional = precioPromocional;
    }
}
