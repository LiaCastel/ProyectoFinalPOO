/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author Usuario
 */
public class Empleado implements IAutenticable 
{
    private String nombre, apellido, usuario, rol;
    private int DNI, contraseña;

    public Empleado(String nombre, String apellido, String usuario, String rol, int DNI, int contraseña) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.usuario = usuario;
        this.rol = rol;
        this.DNI = DNI;
        this.contraseña = contraseña;
    }

    @Override
    public boolean autenticar(String usuario, String clave) 
    {
        if (this.usuario != null && clave != null) 
        {
            if (this.usuario.equals(usuario) && String.valueOf(this.contraseña).equals(clave)) 
            {
                return true;
            }
        }
        return false;
    }
    
    public String VerInfo() {
        return "Nombre:" + nombre +
                "\nApellido:" + apellido + 
                "\nUsuario:" + usuario +
                "\nRol:" + rol +
                "\nDNI:" + DNI + 
                "\nContraseña:" + contraseña;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public int getDNI() {
        return DNI;
    }

    public void setDNI(int DNI) {
        this.DNI = DNI;
    }

    public int getContraseña() {
        return contraseña;
    }

    public void setContraseña(int contraseña) {
        this.contraseña = contraseña;
    }
    
    
    
}
