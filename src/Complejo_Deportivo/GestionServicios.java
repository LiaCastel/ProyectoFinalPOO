/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Complejo_Deportivo;

/**
 *
 * @author sebas
 */
public class GestionServicios 
{
    private ServicioAdicional[] servicios;
    private int contServ;
    private PaquetePromocional[] paquetes;
    private int contPaq;

    public GestionServicios() {
        this.servicios = new ServicioAdicional[100];
        this.contServ = 0;
        this.paquetes = new PaquetePromocional[50];
        this.contPaq = 0;
    }

    public boolean EsAdministrador(Empleado actual) 
    {
        if (actual != null) 
        {
            if (actual.getRol().equals("Administrador")) 
            {
                return true;
            }
        }
        return false;
    }

    public void inrgesarServicio(ServicioAdicional ref, Empleado actual) 
    {
        if (EsAdministrador(actual))
        {
            if (ref == null) 
            {
                System.out.println("Debe ingresar los datos del servicio");
            } 
            else 
            {
                boolean existe = buscarServicio(ref.getCodigo()) != null;
                if (existe == true) 
                {
                    System.out.println("Ya existe un servicio con ese codigo");
                } 
                else 
                {
                    if (contServ < servicios.length) 
                    {
                        servicios[contServ] = ref;
                        contServ++;
                        System.out.println("Servicio registrado correctamente");
                    } 
                    else 
                    {
                        System.out.println("Error, no hay espacio");
                    }
                }
            }
        }
        else
        {
            System.out.println("Solo el Administrador puede registrar servicios");
        }
    }

    public ServicioAdicional buscarServicio(int codigo) 
    {
        for (int i = 0; i < contServ; i++)
            if (servicios[i].getCodigo() == codigo) 
            {
                return servicios[i];                
            }
        return null;
    }
    
    public void modificarServicio(int codigo, ServicioAdicional nuevo, Empleado actual) 
    {
        if (EsAdministrador(actual))
        {
            if (nuevo == null) 
            {
                System.out.println("Debe ingresar los datos del servicio");
            } 
            else 
            {
                int encontrado = 0;
                for (int i = 0; i < contServ; i++) 
                {
                    if (servicios[i].getCodigo() == codigo && encontrado == 0) 
                    {
                        encontrado = 1;
                        boolean mismoCodigo = nuevo.getCodigo() == codigo;
                        if (mismoCodigo == true) 
                        {
                            servicios[i] = nuevo;
                            System.out.println("Servicio modificado correctamente");
                        } 
                        else 
                        {
                            boolean ocupado = buscarServicio(nuevo.getCodigo()) != null;
                            if (ocupado == false) 
                            {
                                servicios[i] = nuevo;
                                System.out.println("Servicio modificado correctamente");
                            } 
                            else 
                            {
                                System.out.println("Ya existe un servicio con ese codigo");
                            }
                        }
                    }
                }
                if (encontrado == 0) 
                {
                    System.out.println("Servicio no encontrado");
                }
            }
        }
        else
        {
            System.out.println("Solo el Administrador puede modificar servicios");
        }
    }
    
    public void eliminarServicio(int codigo, Empleado actual)
    {
        if (EsAdministrador(actual))
        {
            int encontrado = 0;
            for (int i = 0; i < contServ; i++)
            {
                if (servicios[i].getCodigo() == codigo)
                {
                    for (int j = i; j < contServ - 1; j++)
                    {
                        servicios[j] = servicios[j + 1];
                    }
                    servicios[contServ - 1] = null;
                    contServ--;
                    encontrado = 1;
                    System.out.println("Servicio eliminado correctamente");
                    break;
                }
            }
            if (encontrado == 0)
            {
                System.out.println("Servicio no encontrado");
            }
        }
        else
        {
            System.out.println("Solo el Administrador puede eliminar servicios");
        }
    }

    public void inrgesarPaquetes(PaquetePromocional ref, Empleado actual) 
    {
        if (EsAdministrador(actual))
        {
            if (ref == null) 
            {
                System.out.println("Debe ingresar los datos del paquete");
            } 
            else 
            {
                boolean existe = buscarPaquete(ref.getCodigo()) != null;
                if (existe == true) 
                {
                    System.out.println("Ya existe un paquete con ese codigo");
                } 
                else 
                {
                    if (contPaq < paquetes.length) 
                    {
                        paquetes[contPaq] = ref;
                        contPaq++;
                        System.out.println("Paquete registrado correctamente");
                    } 
                    else 
                    {
                        System.out.println("Error, no hay espacio");
                    }
                }
            }
        }
        else
        {
            System.out.println("Solo el Administrador puede registrar paquetes");
        }
    } 
    
    public PaquetePromocional buscarPaquete(int codigo) 
    {
        for (int i = 0; i < contPaq; i++)
            if (paquetes[i].getCodigo() == codigo) 
            {
                return paquetes[i];                
            }
        return null;
    }
    
    public void modificarPaquetes(int codigo, PaquetePromocional nuevo, Empleado actual) 
    {
        if (EsAdministrador(actual))
        {
            if (nuevo == null) 
            {
                System.out.println("Debe ingresar los datos del paquete");
            } 
            else 
            {
                int encontrado = 0;
                for (int i = 0; i < contPaq; i++) 
                {
                    if (paquetes[i].getCodigo() == codigo && encontrado == 0) 
                    {
                        encontrado = 1;
                        boolean mismoCodigo = nuevo.getCodigo() == codigo;
                        if (mismoCodigo == true) 
                        {
                            paquetes[i] = nuevo;
                            System.out.println("Paquete modificado correctamente");
                        } 
                        else 
                        {
                            boolean ocupado = buscarPaquete(nuevo.getCodigo()) != null;
                            if (ocupado == false) 
                            {
                                paquetes[i] = nuevo;
                                System.out.println("Paquete modificado correctamente");
                            } 
                            else 
                            {
                                System.out.println("Ya existe un paquete con ese codigo");
                            }
                        }
                    }
                }
                if (encontrado == 0) 
                {
                    System.out.println("Paquete no encontrado");
                }
            }
        }
        else
        {
            System.out.println("Solo el Administrador puede modificar paquetes");
        }
    }
    
    public void eliminarPaquete(int codigo, Empleado actual)
    {
        if (EsAdministrador(actual))
        {
            int encontrado = 0;
            for (int i = 0; i < contPaq; i++)
            {
                if (paquetes[i].getCodigo() == codigo)
                {
                    for (int j = i; j < contPaq - 1; j++)
                    {
                        paquetes[j] = paquetes[j + 1];
                    }
                    paquetes[contPaq - 1] = null;
                    contPaq--;
                    encontrado = 1;
                    System.out.println("Paquete eliminado correctamente");
                    break;
                }
            }
            if (encontrado == 0)
            {
                System.out.println("Paquete no encontrado");
            }
        }
        else
        {
            System.out.println("Solo el Administrador puede eliminar paquetes");
        }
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

    public PaquetePromocional[] getPaquetes() {
        return paquetes;
    }

    public void setPaquetes(PaquetePromocional[] paquetes) {
        this.paquetes = paquetes;
    }

    public int getContPaq() {
        return contPaq;
    }

    public void setContPaq(int contPaq) {
        this.contPaq = contPaq;
    }
}
