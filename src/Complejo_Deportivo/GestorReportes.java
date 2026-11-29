/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author Acer
 */
public class GestorReportes {
     
    private GestionCanchas gc;
    private GestionEmpleados ge;
    private GestionJugadores gj;
    private GestionReserva gr;

    public GestorReportes(GestionCanchas gc, GestionEmpleados ge, GestionJugadores gj, GestionReserva gr) {
        this.gc = gc;
        this.ge = ge;
        this.gj = gj;
        this.gr = gr;
    }
    
    
    public ReporteOcupacion reporteOcupacion(String fechaIni, String fechaFin) 
    {
        ReporteOcupacion rep = new ReporteOcupacion(fechaIni, fechaFin, "", 0.0);

        int[] horasPorCancha = new int[gc.getConta()];
        int totalHoras = 0;

        for (int i = 0; i < gc.getConta(); i++) 
        {
            Cancha c = gc.ObtenerPorPos(i);
            int horasRes = 0;

            for (int j = 0; j < gr.getConta(); j++) 
            {
                Reserva r = gr.ObtenerPorPos(j);

                if (r.getCancha().getCodigo() == c.getCodigo()) 
                {
                    if (r.getEstado().equals(Reserva.CANCELADA) == false) 
                    {
                        horasRes = horasRes + r.getDuracionHoras();
                    }
                }
            }

            horasPorCancha[i] = horasRes;
            totalHoras = totalHoras + horasRes;
        }

        for (int i = 0; i < gc.getConta(); i++) 
        {
            rep.agregarDetalle(gc.ObtenerPorPos(i), horasPorCancha[i], totalHoras);
        }

        rep.Generar();
        return rep;
    }

    public ReporteProductividad reporteProductividad(String fechaIni, String fechaFin) 
    {
        ReporteProductividad rep = new ReporteProductividad(fechaIni, fechaFin, "", 0.0);

        for (int i = 0; i < ge.getConta(); i++) 
        {
            Empleado emp = ge.obtenerPorPos(i);

            if (emp.getRol().equals("Recepcionista") || emp.getRol().equals("Encargado de Cancha")) 
            {
                int cantReservas = 0;
                int cantPartidos = 0;

                for (int j = 0; j < gr.getConta(); j++) 
                {
                    Reserva r = gr.ObtenerPorPos(j);

                    if (emp.getRol().equals("Recepcionista")
                            && r.getRecepcionista() != null
                            && r.getRecepcionista().getDNI() == emp.getDNI()) 
                    {
                        cantReservas++;
                    } else if (emp.getRol().equals("Encargado de Cancha")
                            && r.getEncargado() != null
                            && r.getEncargado().getDNI() == emp.getDNI()) 
                    {
                        cantPartidos++;
                    }
                }

                rep.agregarDetalle(emp, cantReservas, cantPartidos);
            }
        }

        rep.Generar();
        return rep;
    }

    public ReporteJugadoresFrecuentes reporteJugadoresFrecuentes() 
    {
        ReporteJugadoresFrecuentes rep = new ReporteJugadoresFrecuentes("", 0.0);
        int n = gj.getConta();
        Jugador[] aux = new Jugador[n];

        for (int i = 0; i < n; i++) 
        {
            aux[i] = gj.ObtenerPorPos(i);
        }
        for (int i = 0; i < n - 1; i++) 
        {
            for (int j = 0; j < n - 1 - i; j++) 
            {
                if (aux[j].getReservasFinalizadas() < aux[j + 1].getReservasFinalizadas()) 
                {
                    Jugador temp = aux[j];
                    aux[j] = aux[j + 1];
                    aux[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < n; i++) 
        {
            rep.agregarJugador(aux[i]);
        }
        rep.Generar();
        return rep;
    }

    public ReporteIngresos reporteIngresos(String fechaIni, String fechaFin) 
    {
        ReporteIngresos rep = new ReporteIngresos(fechaIni, fechaFin, "", 0.0);

        for (int i = 0; i < gr.getConta(); i++) 
        {
            Reserva r = gr.ObtenerPorPos(i);

            if (r.getEstado().equals(Reserva.FINALIZADA)) 
            {
                double alquiler = 0.0;
                for (int h = 0; h < r.getDuracionHoras(); h++) 
                {
                    alquiler = alquiler + r.getCancha().CalcularTarifa(r.getHoraInicio() + h);
                }
                double descuento = r.getTitular().CalcularDescuento(alquiler);
                double mCancha = alquiler - descuento;
                double mServicios = 0.0;
                for (int s = 0; s < r.getContaServ(); s++) 
                {
                    ServicioAdicional serv = r.ObtenerServicioPorPos(s);
                    int cant = r.ObtenerCantidadServicioPorPos(s);
                    mServicios = mServicios + (serv.getPrecioUnitario() * cant);
                }
                double mPaquetes = 0.0;
                for (int p = 0; p < r.getContaPaq(); p++) 
                {
                    PaquetePromocional paq = r.ObtenerPaquetePorPos(p);
                    mPaquetes = mPaquetes + paq.calcularPrecio();
                }
                rep.agregarDetalle(r, mCancha, mServicios, mPaquetes);
            }
        }
        rep.Generar();
        return rep;
    }
}
    
