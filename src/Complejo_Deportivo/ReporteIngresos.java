/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author Acer
 */
public class ReporteIngresos extends Reporte{
    
    private String fechaIni, fechaFin;
    private Reserva[] reservas;
    private double[] montosCancha;
    private double[] montosServicios;
    private double[] montosPaquetes;
    private int conta;
    private double totalCanchas;
    private double totalServicios;
    private double totalPaquetes;

    public ReporteIngresos(String fechaIni, String fechaFin, String resumen, double total) {
        super(resumen, total);
        this.fechaIni = fechaIni;
        this.fechaFin = fechaFin;
        this.reservas = new Reserva[500];
        this.montosCancha = new double[500];
        this.montosServicios = new double[500];
        this.montosPaquetes = new double[500];
        this.conta = 0;
        this.totalCanchas = 0.0;
        this.totalServicios = 0.0;
        this.totalPaquetes = 0.0;
    }
    
    public void agregarDetalle(Reserva r, double mCancha, double mServicios, double mPaquetes) {
        if (r != null && conta < reservas.length) {
            reservas[conta] = r;
            montosCancha[conta] = mCancha;
            montosServicios[conta] = mServicios;
            montosPaquetes[conta] = mPaquetes;
            conta++;
        }
    }
    
    @Override
    public void Generar()
    {
        totalCanchas = 0.0;
        totalServicios = 0.0;
        totalPaquetes = 0.0;
        for (int i = 0; i < conta; i++) {
            this.totalCanchas = this.totalCanchas + montosCancha[i];
            this.totalServicios = this.totalServicios + montosServicios[i];
            this.totalPaquetes = this.totalPaquetes + montosPaquetes[i];
        }
        
        this.total = this.totalCanchas + this.totalServicios + this.totalPaquetes;
        this.resumen = "Reporte de Ingresos (" + fechaIni + " al " + fechaFin + ")" +
                       "\nAlquiler de Canchas: S/ " + this.totalCanchas +
                       "\nServicios Adicionales: S/ " + this.totalServicios +
                       "\nPaquetes Promocionales: S/ " + this.totalPaquetes +
                       "\nTotal General: S/ " + this.total;
    }
    
    public Reserva obtenerReservaPorPos(int pos) {
        if (pos >= 0 && pos < conta) {
            return reservas[pos];
        }
        return null;
    }

    public double obtenerMontoCanchaPorPos(int pos) {
        if (pos >= 0 && pos < conta) {
            return montosCancha[pos];
        }
        return 0.0;
    }

    public double obtenerMontoServiciosPorPos(int pos) {
        if (pos >= 0 && pos < conta) {
            return montosServicios[pos];
        }
        return 0.0;
    }

    public double obtenerMontoPaquetesPorPos(int pos) {
        if (pos >= 0 && pos < conta) {
            return montosPaquetes[pos];
        }
        return 0.0;
    }

    public double obtenerSubtotalPorPos(int pos) {
        if (pos >= 0 && pos < conta) {
            return montosCancha[pos] + montosServicios[pos] + montosPaquetes[pos];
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

    public double getTotalCanchas() {
        return totalCanchas;
    }

    public double getTotalServicios() {
        return totalServicios;
    }

    public double getTotalPaquetes() {
        return totalPaquetes;
    }
    
    
    
}
