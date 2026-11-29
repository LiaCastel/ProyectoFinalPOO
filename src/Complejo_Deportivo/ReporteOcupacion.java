/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author Acer
 */
public class ReporteOcupacion extends Reporte {
    
    private String fechaIni, fechaFin;
    private Cancha[] canchas;
    private int[] horasReservadas;
    private double[] porcentajes;
    private int conta;

    public ReporteOcupacion(String fechaIni, String fechaFin, String resumen, double total) {
        super(resumen, total);
        this.fechaIni = fechaIni;
        this.fechaFin = fechaFin;
        this.canchas = new Cancha[50];
        this.horasReservadas = new int[50];
        this.porcentajes = new double [50];
        this.conta = 0;
    }
    
    public void agregarDetalle(Cancha c, int horasRes, int horasDisp) {
        if (c != null && conta < canchas.length) {
            canchas[conta] = c;
            horasReservadas[conta] = horasRes;
            if (horasDisp > 0) {
                double porc = (horasRes * 100.0) / horasDisp;
                porcentajes[conta] = Math.round(porc * 100.0) / 100.0;
            } else {
                porcentajes[conta] = 0.0;
            }
            conta++;
        }
    }
    
    @Override
    public void Generar()
    {
        int sum = 0;
        for (int i = 0; i < conta; i++) 
        {
            sum = sum + horasReservadas[i];
        }
        
        this.total = sum;
        this.resumen = "Reporte de Ocupacion de (" + fechaIni + " al " + fechaFin + ")" +
                "\nTotal de horas reservadas: " + (int)this.total + " horas";
    }
    
    public Cancha obtenerCanchaPorPos(int pos) {
        if (pos >= 0 && pos < conta) {
            return canchas[pos];
        }
        return null;
    }
    
    public int obtenerHorasResPorPos(int pos) {
        if (pos >= 0 && pos < conta) {
            return horasReservadas[pos];
        }
        return 0;
    }

    public double obtenerPorcentajePorPos(int pos) {
        if (pos >= 0 && pos < conta) {
            return porcentajes[pos];
        }
        return 0.0;
    }

    public String getFechaIni() {
        return fechaIni;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public int getConta() {
        return conta;
    }
    
    
}
