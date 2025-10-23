package Controller;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import Models.*;
import Exceptions.*;

/**
 * Controlador que mantiene colecciones y persiste en CSV.
 */
public class FileManager {
    private List<Cliente> clientes = new ArrayList<>();
    private List<Alojamiento> alojamientos = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();
    private List<Pago> pagos = new ArrayList<>();

    // --- Métodos para registrar ---
    public void registrarCliente(Cliente c) {
        clientes.add(c);
    }

    public void registrarAlojamiento(Alojamiento a) {
        alojamientos.add(a);
    }

    /**
     * Crea reserva y calcula total. Lanza excepción si fechas inválidas o cliente no existe.
     */
    public Reserva crearReserva(String idReserva, String clienteId, String codigoAlojamiento,
                                LocalDate entrada, LocalDate salida)
            throws FechaInvalidaException, ClienteNoEncontradoException {
        if (salida.isBefore(entrada) || salida.equals(entrada)) {
            throw new FechaInvalidaException("Fecha de salida debe ser posterior a la de entrada.");
        }

        Cliente cliente = buscarClientePorId(clienteId).orElseThrow(
                () -> new ClienteNoEncontradoException("Cliente con ID " + clienteId + " no encontrado.")
        );

        Alojamiento alojamiento = buscarAlojamientoPorCodigo(codigoAlojamiento)
                .orElseThrow(() -> new IllegalArgumentException("Alojamiento no encontrado: " + codigoAlojamiento));

        Reserva r = new Reserva(idReserva, cliente, alojamiento, entrada, salida);
        r.calcularTotal();
        reservas.add(r);
        return r;
    }

    public void registrarPago(Pago p) {
        p.registrarPago();
        pagos.add(p);
    }

    // --- Búsquedas ---
    public Optional<Cliente> buscarClientePorId(String id) {
        return clientes.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public Optional<Alojamiento> buscarAlojamientoPorCodigo(String codigo) {
        return alojamientos.stream().filter(a -> a.getCodigo().equals(codigo)).findFirst();
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    // --- Persistencia CSV ---
    public void guardarDatosCSV() throws ArchivoNoEncontradoException {
        try {
            guardarClientesCSV("clientes.csv");
            guardarAlojamientosCSV("alojamientos.csv");
            guardarReservasCSV("reservas.csv");
            guardarPagosCSV("pagos.csv");
        } catch (IOException e) {
            throw new ArchivoNoEncontradoException("Error al guardar CSV: " + e.getMessage());
        }
    }

    private void guardarClientesCSV(String ruta) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            bw.write("id,nombre,email");
            bw.newLine();
            for (Cliente c : clientes) {
                bw.write(c.toCSV());
                bw.newLine();
            }
        }
    }

    private void guardarAlojamientosCSV(String ruta) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            // Encabezado: tipo,codigo,nombre,ubicacion,precio,... (campos extra según tipo)
            bw.write("tipo,codigo,nombre,ubicacion,precio,extra1,extra2");
            bw.newLine();
            for (Alojamiento a : alojamientos) {
                bw.write(a.toCSV());
                bw.newLine();
            }
        }
    }

    private void guardarReservasCSV(String ruta) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            bw.write("idReserva,clienteId,alojamientoCodigo,fechaEntrada,fechaSalida,total");
            bw.newLine();
            for (Reserva r : reservas) {
                bw.write(r.toCSV());
                bw.newLine();
            }
        }
    }

    private void guardarPagosCSV(String ruta) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            bw.write("idPago,monto,metodoPago,fechaPago");
            bw.newLine();
            for (Pago p : pagos) {
                bw.write(p.toCSV());
                bw.newLine();
            }
        }
    }

    

    


    
}