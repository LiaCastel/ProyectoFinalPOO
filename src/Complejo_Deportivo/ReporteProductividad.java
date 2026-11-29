/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author Acer
 */
public class ReporteProductividad extends Reporte{
    
    private String fechaIni, fechaFin;
    private Empleado[] empleados;
    private int[] reservasRegistradas;
    private int[] partidosSupervisados;
    private int conta;

    public ReporteProductividad(String fechaIni, String fechaFin, String resumen, double total) {
        super(resumen, total);
        this.fechaIni = fechaIni;
        this.fechaFin = fechaFin;
        this.empleados = new Empleado[200];
        this.reservasRegistradas = new int[200];
        this.partidosSupervisados = new int[200];
        this.conta = 0;
    }
    
    public void agregarDetalle(Empleado emp, int cantReservas, int cantPartidos) {
        if (emp != null && conta < empleados.length) {
            empleados[conta] = emp;
            reservasRegistradas[conta] = cantReservas;
            partidosSupervisados[conta] = cantPartidos;
            conta++;
        }
    }
    
    @Override
    public void Generar()
    {
        int sumaReservas = 0;
        int sumaPartidos = 0;
        for (int i = 0; i < conta; i++) 
        {
            sumaReservas = sumaReservas + reservasRegistradas[i];
            sumaPartidos = sumaPartidos + partidosSupervisados[i];
        }
        this.total = sumaReservas + sumaPartidos;
        this.resumen = "Reporte de Productividad (" + fechaIni + " al " + fechaFin + ")" +
                       "\nReservas registradas (Recepcionistas): " + sumaReservas +
                       "\nPartidos supervisados (Encargados): " + sumaPartidos +
                       "\nTotal de operaciones: " + (int) this.total;
        
    }
    
    
    public Empleado obtenerEmpleadoPorPos(int pos) {
        if (pos >= 0 && pos < conta) {
            return empleados[pos];
        }
        return null;
    }

    public int obtenerReservasPorPos(int pos) {
        if (pos >= 0 && pos < conta) {
            return reservasRegistradas[pos];
        }
        return 0;
    }

    public int obtenerPartidosPorPos(int pos) {
        if (pos >= 0 && pos < conta) {
            return partidosSupervisados[pos];
        }
        return 0;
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
