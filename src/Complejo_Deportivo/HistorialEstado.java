/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author sebas
 */
public class HistorialEstado 
{
    private String fechaHora;
    private String estadoAnterior;
    private String estadoNuevo;
    private String observacion;

    public HistorialEstado(String fechaHora, String estadoAnterior,
                           String estadoNuevo, String observacion) {
        this.fechaHora = fechaHora;
        this.estadoAnterior = estadoAnterior;
        this.estadoNuevo = estadoNuevo;
        this.observacion = observacion;
    }

    public String VerInfo() {
        String ant;
        if (estadoAnterior == null) {
            ant = "(inicio)";
        } else {
            ant = estadoAnterior;
        }
        String obs = "";
        if (observacion != null && observacion.equals("") == false) {
            obs = " (" + observacion + ")";
        }
        return fechaHora + " : " + ant + " -> " + estadoNuevo + obs;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getEstadoAnterior() {
        return estadoAnterior;
    }

    public void setEstadoAnterior(String estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
    }

    public String getEstadoNuevo() {
        return estadoNuevo;
    }

    public void setEstadoNuevo(String estadoNuevo) {
        this.estadoNuevo = estadoNuevo;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}
