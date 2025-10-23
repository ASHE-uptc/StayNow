import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;
import Models.*;
import View.MainMenu;
import Exceptions.*;
import Controller.*;

/**
 * Clase principal App con el menú principal.
 */
public class App {
    static FileManager controlador = new FileManager();
    static Scanner ent=new Scanner(System.in);
    MainMenu mainMenux=new MainMenu();

    private List<Cliente> clientes = new ArrayList<>();
    private List<Alojamiento> alojamientos = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();
    private List<Pago> pagos = new ArrayList<>();
    
    public static void main(String[] args) {
        System.out.println("-------------- StayNow --------------");
        boolean exit=true;
        while (exit) {
            MainMenu mainMenux=new MainMenu();
            mainMenux.mostrarMenu();
            
            int optn=ent.nextInt();
            try {
                switch (optn) {

                    case 1:
                    ent.nextLine();
                        opcionRegistrarCliente(); 
                    break;

                    case 2:
                    ent.nextLine();
                        opcionRegistrarAlojamiento(); 
                    break;

                    case 3:
                    ent.nextLine();

                        opcionCrearReserva(); 
                    break;

                    case 4:
                    ent.nextLine();
                    
                        opcionMostrarReservas();
                    
                    break;
                    case 5:
                    ent.nextLine();
                    
                        opcionRegistrarPago(); 
                
                    break;

                    case 6:
                    ent.nextLine();
                    
                    exit=false; 
                    break;

                default: System.out.println("Opción inválida."); 
                    break;

                }
            } catch (Exception e) {
                System.out.println("Novedad: "+e.getMessage());
            }
        }
        System.out.println("Saliendo...");
    }

    public static void opcionRegistrarCliente() {

        System.out.println("ID cliente: ");
        String id=ent.nextLine();

        System.out.println("nombre: ");
        String nombre=ent.nextLine();

        System.out.println("Email: ");
        String email=ent.nextLine();

        Cliente client=new Cliente(id, nombre, email);
        controlador.registrarCliente(client);

        System.out.println("Cliente registrado exitosamente.");
    }

    private static void opcionRegistrarAlojamiento() {
        System.out.println("Tipos: 1) Hotel  2) Apartamento 3)Cabaña");
        System.out.println("Seleccione tipo: ");
        int tipo=ent.nextInt(); ent.nextLine();
        System.out.println("Código: ");
        String codigo=ent.nextLine();
        System.out.println("Nombre: ");
        String nombre=ent.nextLine();
        System.out.println("Ubicación: ");
        String ubicacion=ent.nextLine();
        System.out.println("Precio por noche: ");
        double precio=Double.parseDouble(ent.nextLine());

        switch (tipo) {
            case 1: {
                System.out.println("Estrellas: ");
                int estrellas=ent.nextInt();
                System.out.println("Servicio desayuno (true/false): ");
                boolean desayuno=Boolean.parseBoolean(ent.nextLine());
                controlador.registrarAlojamiento(new Hotel(codigo, nombre, ubicacion, precio, estrellas, desayuno));
                break;
            }
            case 2: {
                System.out.println("Numero habitaciones: ");
                int nh=ent.nextInt();
                System.out.println("Tiene parqueadero (true/false): ");
                boolean p=Boolean.parseBoolean(ent.nextLine());
                controlador.registrarAlojamiento(new Apartamento(codigo, nombre, ubicacion, precio, nh, p));
                break;
            }
            case 3: {
                System.out.println("Zona (playa/montaña/urbana): ");
                String zona = ent.nextLine();
                System.out.println("Capacidad personas: ");
                int cap = ent.nextInt();
                controlador.registrarAlojamiento(new Cabagna(codigo, nombre, ubicacion, precio, zona, cap));
                break;
            }
            default:
                System.out.println("Tipo inválido. Vuelva a intentarlo.");
                return;
        }
        System.out.println("Alojamiento Registrado con éxito!");
    }

    private static void opcionCrearReserva() {
        System.out.println("Id cliente: ");
        String clienteId = ent.nextLine();
        System.out.println("Código alojamiento: ");
        String codigoAloj = ent.nextLine();
        System.out.println("Fecha entrada (YYYY-MM-DD): ");
        String fe = ent.nextLine();
        System.out.println("Fecha salida (YYYY-MM-DD): ");
        String fs = ent.nextLine();

        try {
            LocalDate entrada = LocalDate.parse(fe);
            LocalDate salida = LocalDate.parse(fs);
            String idReserva = UUID.randomUUID().toString();
            Reserva r = controlador.crearReserva(idReserva, clienteId, codigoAloj, entrada, salida);
            System.out.println("Reserva creada: "+r);
        } catch (DateTimeParseException dtp) {
            System.out.println("Formato de Fecha Inválido.");
        } catch (FechaInvalidaException | ClienteNoEncontradoException ex) {
            System.out.println("Novedad creando reserva: " + ex.getMessage());
        } catch (IllegalArgumentException ia) {
            System.out.println("Novedad: " + ia.getMessage());
        }
    }

    private static void opcionMostrarReservas() {
        List<Reserva> reservas=controlador.getReservas();
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas realizadas. Cree una por lo menos.");
        } else {
            for (Reserva r : reservas) {
                System.out.println(r);
            }
        }
    }

    private static void opcionRegistrarPago() {
        System.out.println("Monto: ");
        double monto=ent.nextDouble();
        System.out.println("Método pago: ");
        String metodo=ent.nextLine();
        Pago p=new Pago(monto, metodo);
        controlador.registrarPago(p);
        System.out.println("Pago registrado: "+p);
    }

}
