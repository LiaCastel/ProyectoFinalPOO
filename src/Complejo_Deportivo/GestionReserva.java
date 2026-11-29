/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author sebas
 */
public class GestionReserva 
{
    private Reserva[] arreglo;
    private int conta;

    public GestionReserva() 
    {
        arreglo = new Reserva[500];
        conta = 0;
    }

    public boolean EsRecepcionista(Empleado actual) 
    {
        if (actual != null) 
        {
            if (actual.getRol().equals("Recepcionista")) 
            {
                return true;
            }
        }
        return false;
    }

    public boolean EsEncargadoCancha(Empleado actual) 
    {
        if (actual != null) 
        {
            if (actual.getRol().equals("Encargado de Cancha")) 
            {
                return true;
            }
        }
        return false;
    }

    // Buscar / Obtener
    public Reserva Buscar(int numero) 
    {
        for (int i = 0; i < conta; i++) 
        {
            if (arreglo[i].getNumero() == numero) 
            {
                return arreglo[i];
            }
        }
        return null;
    }

    public Reserva ObtenerPorPos(int pos) 
    {
        if (pos >= 0 && pos < conta) 
        {
            return arreglo[pos];
        } 
        else 
        {
            return null;
        }
    }

    // RF05: Crear reserva con todas las validaciones
    public Reserva CrearReserva(String fecha, int horaInicio, int duracion, Jugador titular, Cancha cancha, Empleado actual) 
    {
        if (EsRecepcionista(actual) == false) 
        {
            System.out.println("Solo el Recepcionista puede crear reservas");
            return null;
        }

        Reserva r = new Reserva(fecha, horaInicio, duracion, titular, cancha, actual);
        boolean ok = true;

        if (r.ValidarDuracion() == false) 
        {
            System.out.println("Error: la duracion debe ser de 1 a 3 horas.");
            ok = false;
        }
        if (ok == true && r.ValidarHorario() == false) 
        {
            System.out.println("Error: el horario debe estar entre 08:00 y 23:00.");
            ok = false;
        }
        if (ok == true && r.ValidarDisponibilidad() == false) 
        {
            System.out.println("Error: la cancha esta en mantenimiento.");
            ok = false;
        }
        if (ok == true) 
        {
            for (int i = 0; i < conta; i++) 
            {
                if (r.VerificarCruce(arreglo[i]) == true) 
                {
                    Reserva otra = arreglo[i];
                    System.out.println("La cancha " + cancha.getCodigo() +
                            " ya esta reservada de " + otra.getHoraInicio() +
                            ":00 a " + (otra.getHoraInicio() + otra.getDuracionHoras()) + ":00");
                    ok = false;
                }
            }
        }
        if (ok == true && conta == arreglo.length) 
        {
            System.out.println("Reservas llenas");
            ok = false;
        }
        if (ok == true) 
        {
            arreglo[conta] = r;
            conta++;
            System.out.println("Reserva creada con numero " + r.getNumero());
            return r;
        } 
        else 
        {
            return null;
        }
    }

    // Validaciones adicionales después de agregar participantes/servicios
    public boolean ValidarCapacidadYStock(Reserva r) {
        if (r.ValidarCapacidad() == false) 
        {
            System.out.println("Error: participantes superan la capacidad de la cancha.");
            return false;
        }
        if (r.ValidarStock() == false) 
        {
            System.out.println("Error: no hay stock suficiente de los servicios.");
            return false;
        }
        return true;
    }

    // RF06: Confirmar (adelanto 50%)
    public void ConfirmarReserva(int numero, double monto, Empleado actual) 
    {
        if (EsRecepcionista(actual)) {
            Reserva r = Buscar(numero);
            if (r != null) {
                r.Confirmar(monto);
            } 
            else 
            {
                System.out.println("Reserva no encontrada");
            }
        } 
        else 
        {
            System.out.println("Solo el Recepcionista puede confirmar reservas");
        }
    }

    // RF06: Iniciar partido (Encargado)
    public void IniciarPartido(int numero, Empleado actual) 
    {
        if (EsEncargadoCancha(actual)) 
        {
            Reserva r = Buscar(numero);
            if (r != null) 
            {
                r.Iniciar(actual);
            } 
            else 
            {
                System.out.println("Reserva no encontrada");
            }
        } 
        else 
        {
            System.out.println("Solo el Encargado de Cancha puede iniciar partidos");
        }
    }

    // RF06 + RF07: Finalizar y emitir comprobante
    public void FinalizarReserva(int numero, String tipoComprobante, String ruc, String razonSocial, Empleado actual, GestionJugadores gj) 
    {
        if (EsEncargadoCancha(actual)) 
        {
            Reserva r = Buscar(numero);
            if (r != null) 
            {
                if (r.getEstado().equals(Reserva.EN_JUEGO)) 
                {
                    r.Finalizar(tipoComprobante, ruc, razonSocial);
                    gj.IncrementarReservas(r.getTitular().getDNI());
                } 
                else 
                {
                    System.out.println("La reserva no esta En Juego");
                }
            } 
            else 
            {
                System.out.println("Reserva no encontrada");
            }
        } 
        else 
        {
            System.out.println("Solo el Encargado de Cancha puede finalizar partidos");
        }
    }

    // RF06: Cancelar
    public void CancelarReserva(int numero, int horasAnticipacion, Empleado actual) 
    {
        if (EsRecepcionista(actual)) 
        {
            Reserva r = Buscar(numero);
            if (r != null) 
            {
                r.Cancelar(horasAnticipacion);
            } 
            else 
            {
                System.out.println("Reserva no encontrada");
            }
        } 
        else 
        {
            System.out.println("Solo el Recepcionista puede cancelar reservas");
        }
    }

    public int getConta() { 
        return conta; 
    }
}
