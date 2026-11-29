/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author Acer
 */
public class ReporteJugadoresFrecuentes extends Reporte {
    
    private Jugador[] jugadores;
    private int conta;

    public ReporteJugadoresFrecuentes(String resumen, double total) {
        super(resumen, total);
        this.jugadores = new Jugador[300];
        this.conta = 0;
    }
    
    
    public void agregarJugador(Jugador j) {
        if (j != null && conta < jugadores.length) {
            jugadores[conta] = j;
            conta++;
        }
    }
    
    @Override
    public void Generar()
    {
        int suma = 0;
        for (int i = 0; i < conta; i++) 
        {
            suma = suma + jugadores[i].getReservasFinalizadas();
        }
        this.total = suma;
        this.resumen = "Ranking de Jugadores Frecuentes :" +
                       "\nTotal de reservas finalizadas: " + (int) this.total;
    }
    
    public Jugador obtenerJugadorPorPos(int pos) {
        if (pos >= 0 && pos < conta) {
            return jugadores[pos];
        }
        return null;
    }

    public int getConta() {
        return conta;
    }
    
    
}
