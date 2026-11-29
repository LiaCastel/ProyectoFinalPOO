/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author sebas
 */
public class Reserva 
{
    public static final String PENDIENTE  = "Pendiente";
    public static final String CONFIRMADA = "Confirmada";
    public static final String EN_JUEGO   = "En Juego";
    public static final String FINALIZADA = "Finalizada";
    public static final String CANCELADA  = "Cancelada";

    private int numero, horaInicio, duracionHoras;
    private String fecha, estado;
    private double adelanto, total, saldo;

    private Jugador titular;
    private Cancha cancha;
    private Empleado recepcionista;
    private Empleado encargado;

    private Jugador[] participantes;
    private int contaPart;

    private ServicioAdicional[] servicios;
    private int[] cantServ;
    private int contaServ;

    private PaquetePromocional[] paquetes;
    private int contaPaq;

    private Incidencia[] incidencias;
    private int contaInc;

    private HistorialEstado[] historial;
    private int contaHist;

    private Comprobante comprobante;

    private static int correlativo = 1;

    public Reserva(String fecha, int horaInicio, int duracionHoras, Jugador titular, Cancha cancha, Empleado recepcionista) {
        this.numero = correlativo;
        correlativo = correlativo + 1;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracionHoras = duracionHoras;
        this.titular = titular;
        this.cancha = cancha;
        this.recepcionista = recepcionista;
        this.estado = PENDIENTE;

        this.participantes = new Jugador[30];
        this.servicios = new ServicioAdicional[20];
        this.cantServ = new int[20];
        this.paquetes = new PaquetePromocional[10];
        this.incidencias = new Incidencia[10];
        this.historial = new HistorialEstado[20];

        this.contaPart = 0;
        this.contaServ = 0;
        this.contaPaq = 0;
        this.contaInc = 0;
        this.contaHist = 0;

        RegistrarHistorial(null, PENDIENTE, "Reserva creada");
    }

    // ---------- Historial ----------
    private void RegistrarHistorial(String ant, String nuevo, String obs) 
    {
        if (contaHist < historial.length) 
        {
            historial[contaHist] = new HistorialEstado("Ahora", ant, nuevo, obs);
            contaHist++;
        }
    }

    // ---------- Agregar ----------
    public boolean AgregarParticipante(Jugador j) 
    {
        if (j == null) 
        {
            return false;
        }
        if (contaPart == participantes.length) 
        {
            return false;
        }
        int repetido = 0;
        for (int i = 0; i < contaPart; i++) 
        {
            if (participantes[i].getDNI() == j.getDNI()) 
            {
                repetido++;
            }
        }
        if (repetido > 0) {
            return false;
        }
        participantes[contaPart] = j;
        contaPart++;
        return true;
    }

    public boolean AgregarServicio(ServicioAdicional s, int cantidad) 
    {
        if (s == null) 
        {
            return false;
        }
        if (cantidad <= 0) {
            
            return false;
        }
        if (contaServ == servicios.length) 
        {
            return false;
        }
        if (s.hayStock(cantidad) == false) 
        {
            return false;
        }
        servicios[contaServ] = s;
        cantServ[contaServ] = cantidad;
        contaServ++;
        return true;
    }

    public boolean AgregarPaquete(PaquetePromocional p) {
        if (p == null) {
            return false;
        }
        if (contaPaq == paquetes.length) {
            return false;
        }
        int repetido = 0;
        for (int i = 0; i < contaPaq; i++) {
            if (paquetes[i].getCodigo() == p.getCodigo()) {
                repetido++;
            }
        }
        if (repetido > 0) {
            return false;
        }
        paquetes[contaPaq] = p;
        contaPaq++;
        return true;
    }

    public void AgregarIncidencia(Incidencia i) {
        if (i != null && contaInc < incidencias.length) {
            incidencias[contaInc] = i;
            contaInc++;
        }
    }


    
    public boolean ValidarDuracion() 
    {
        if (duracionHoras >= 1 && duracionHoras <= 3) 
        {
            return true;
        } 
        else 
        {
            return false;
        }
    }

    public boolean ValidarHorario() 
    {
        if (horaInicio >= 8 && (horaInicio + duracionHoras) <= 23) 
        {
            return true;
        } 
        else 
        {
            return false;
        }
    }

    public boolean ValidarCapacidad() 
    {
        if (contaPart <= cancha.getCapacidadMaxima()) 
        {
            return true;
        } 
        else 
        {
            return false;
        }
    }

    public boolean ValidarStock() 
    {
        boolean ok = true;
        for (int i = 0; i < contaServ; i++) 
        {
            if (servicios[i].hayStock(cantServ[i]) == false) 
            {
                ok = false;
            }
        }
        return ok;
    }

    public boolean ValidarDisponibilidad() 
    {
        return cancha.PuedeReservarse();
    }

    public boolean VerificarCruce(Reserva otra) {
        boolean cruza = false;
        if (otra != null) {
            boolean mismaCancha = (this.cancha.getCodigo() == otra.getCancha().getCodigo());
            boolean mismaFecha = (this.fecha.equals(otra.getFecha()));
            boolean activa = (otra.getEstado().equals(CANCELADA) == false);
            if (mismaCancha == true && mismaFecha == true && activa == true) {
                int fin1 = this.horaInicio + this.duracionHoras;
                int fin2 = otra.getHoraInicio() + otra.getDuracionHoras();
                if (fin1 <= otra.getHoraInicio() || fin2 <= this.horaInicio) {
                    cruza = false;
                } else {
                    cruza = true;
                }
            }
        }
        return cruza;
    }

    // ---------- RF06: Estados ----------
    public void Confirmar(double monto) 
    {
        if (estado.equals(PENDIENTE) && monto > 0) 
        {
            this.adelanto = monto;
            String ant = estado;
            estado = CONFIRMADA;
            RegistrarHistorial(ant, estado, "Adelanto S/ " + monto);
        }
    }

    public void Iniciar(Empleado enc) 
    {
        if (estado.equals(CONFIRMADA)) 
        {
            this.encargado = enc;
            String ant = estado;
            estado = EN_JUEGO;
            cancha.setEstado("Ocupada");
            RegistrarHistorial(ant, estado, "Partido iniciado");
        }
    }

    public void Finalizar(String tipoComprobante, String ruc, String razonSocial) {
        if (estado.equals(EN_JUEGO)) 
        {
            CalcularTotal();

            String ant = estado;
            estado = FINALIZADA;
            cancha.setEstado("Disponible");

            for (int i = 0; i < contaServ; i++) 
            {
                servicios[i].descontarStock(cantServ[i]);
            }

            Comprobante c = GenerarComprobante(tipoComprobante, ruc, razonSocial);
            if (c != null) 
            {
                c.Generar();
                this.comprobante = c;
                RegistrarHistorial(ant, estado, "Partido finalizado");
            } 
            else 
            {
                RegistrarHistorial(ant, estado, "Finalizada sin comprobante valido");
            }
        }
    }

    public void Cancelar(int horasAnticipacion) {
        if (estado.equals(PENDIENTE) || estado.equals(CONFIRMADA)) {
            String ant = estado;
            estado = CANCELADA;
            String obs;
            if (horasAnticipacion >= 24) 
            {
                obs = "Cancelada (" + horasAnticipacion + "h ant.) - adelanto DEVUELTO";
            } 
            else 
            {
                obs = "Cancelada (" + horasAnticipacion + "h ant.) - adelanto RETENIDO";
            }
            RegistrarHistorial(ant, estado, obs);
        }
    }


    
    
    public void CalcularTotal() 
    {
        double subtotal = 0.0;

        // Alquiler: suma hora por hora (por recargo nocturno)
        double alquiler = 0.0;
        for (int h = 0; h < duracionHoras; h++) {
            alquiler = alquiler + cancha.CalcularTarifa(horaInicio + h);
        }

        // Descuento por jugador frecuente (polimórfico)
        double descuento = titular.CalcularDescuento(alquiler);
        subtotal = subtotal + (alquiler - descuento);

        // Servicios
        for (int i = 0; i < contaServ; i++) {
            subtotal = subtotal + (servicios[i].getPrecioUnitario() * cantServ[i]);
        }

        // Paquetes (precio cerrado)
        for (int i = 0; i < contaPaq; i++) {
            subtotal = subtotal + paquetes[i].calcularPrecio();
        }

        // Incidencias
        for (int i = 0; i < contaInc; i++) {
            subtotal = subtotal + incidencias[i].getMonto();
        }

        this.total = subtotal;
        this.saldo = total - adelanto;
    }

    public Comprobante GenerarComprobante(String tipo, String ruc, String razonSocial) {
        Comprobante c = null;
        if (tipo.equals("Factura")) {
            boolean tieneRuc = false;
            if (ruc != null && ruc.equals("") == false) {
                tieneRuc = true;
            }
            boolean tieneRazon = false;
            if (razonSocial != null && razonSocial.equals("") == false) {
                tieneRazon = true;
            }
            if (tieneRuc == true && tieneRazon == true) {
                c = new Factura("F-" + numero, total, adelanto, ruc, razonSocial);
            }
        } else {
            c = new Boleta("B-" + numero, total, adelanto);
        }
        return c;
    }

    public String VerInfo() {
        String cad = "\nReserva #" + numero +
                "\nFecha:" + fecha +
                "\nHora:" + horaInicio + ":00 - " + (horaInicio + duracionHoras) + ":00" +
                "\nCancha:" + cancha.getCodigo() +
                "\nTitular:" + titular.getNombre() + " " + titular.getApellido() +
                "\nEstado:" + estado +
                "\nTotal:" + total +
                "\nAdelanto:" + adelanto +
                "\nSaldo:" + saldo;
        cad = cad + "\n--- Historial ---";
        for (int i = 0; i < contaHist; i++) {
            cad = cad + "\n" + historial[i].VerInfo();
        }
        return cad;
    }

    public int getNumero() { 
        return numero; 
    }
    
    public String getFecha() { 
        return fecha; 
    }
    
    public int getHoraInicio() { 
        return horaInicio; 
    }
    
    public int getDuracionHoras() { 
        return duracionHoras; 
    }
    
    public String getEstado() { 
        return estado; 
    }
    
    public double getAdelanto() { 
        return adelanto; 
    }
    
    public double getTotal() { 
        return total; 
    }
    
    public double getSaldo() { 
        return saldo; 
    }
    
    public Jugador getTitular() { 
        return titular; 
    }
    
    public Cancha getCancha() { 
        return cancha; 
    }
    
    public Comprobante getComprobante() { 
        return comprobante; 
    }
    
    public int getContaPart() { 
        return contaPart;
    }
    
    public int getContaServ() { 
        return contaServ; 
    }
    
    public int getContaPaq() { 
        return contaPaq; 
    }
    
    public int getContaInc() { 
        return contaInc; 
    }
    
    public int getContaHist() { 
        return contaHist; 
    }

    public Empleado getRecepcionista() {
        return recepcionista;
    }

    public void setRecepcionista(Empleado recepcionista) {
        this.recepcionista = recepcionista;
    }

    public Empleado getEncargado() {
        return encargado;
    }

    public void setEncargado(Empleado encargado) {
        this.encargado = encargado;
    }
    
    

    public Jugador ObtenerParticipantePorPos(int pos) {
        if (pos >= 0 && pos < contaPart) {
            return participantes[pos];
        } else {
            return null;
        }
    }
    public ServicioAdicional ObtenerServicioPorPos(int pos) {
        if (pos >= 0 && pos < contaServ) {
            return servicios[pos];
        } else {
            return null;
        }
    }
    public int ObtenerCantidadServicioPorPos(int pos) {
        if (pos >= 0 && pos < contaServ) {
            return cantServ[pos];
        } else {
            return 0;
        }
    }
    public PaquetePromocional ObtenerPaquetePorPos(int pos) {
        if (pos >= 0 && pos < contaPaq) {
            return paquetes[pos];
        } else {
            return null;
        }
    }
    public Incidencia ObtenerIncidenciaPorPos(int pos) {
        if (pos >= 0 && pos < contaInc) {
            return incidencias[pos];
        } else {
            return null;
        }
    }
    public HistorialEstado ObtenerHistorialPorPos(int pos) {
        if (pos >= 0 && pos < contaHist) {
            return historial[pos];
        } else {
            return null;
        }
    }
}
