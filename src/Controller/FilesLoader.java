package Controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import Exceptions.ArchivoNoEncontradoException;
import Models.Alojamiento;
import Models.Apartamento;
import Models.Cabagna;
import Models.Cliente;
import Models.Hotel;
import Models.Pago;
import Models.Reserva;

public class FilesLoader {
    private List<Cliente> clientes = new ArrayList<>();
    private List<Alojamiento> alojamientos = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();
    private List<Pago> pagos = new ArrayList<>();

    /**
     * Carga datos desde CSV. Si un archivo no existe lanza ArchivoNoEncontradoException.
     */
    public void cargarDatosCSV() throws ArchivoNoEncontradoException {
        try {
            cargarClientesCSV("clientes.csv");
            cargarAlojamientosCSV("alojamientos.csv");
            cargarReservasCSV("reservas.csv");
            // pagos opcional
        } catch (FileNotFoundException fnf) {
            throw new ArchivoNoEncontradoException("Archivo CSV no encontrado: " + fnf.getMessage());
        } catch (IOException e) {
            throw new ArchivoNoEncontradoException("Error leyendo CSV: " + e.getMessage());
        }
    }


    private void cargarClientesCSV(String ruta) throws IOException {
        File f = new File(ruta);
        if (!f.exists()) throw new FileNotFoundException(ruta);
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line = br.readLine(); // salto encabezado
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 3) {
                    Cliente c = new Cliente(values[0], values[1], values[2]);
                    clientes.add(c);
                }
            }
        }
    }

    
    private void cargarAlojamientosCSV(String ruta) throws IOException {
        File f = new File(ruta);
        if (!f.exists()) throw new FileNotFoundException(ruta);
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line = br.readLine(); // encabezado
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length < 5) continue;
                String tipo = values[0].trim().toUpperCase();
                switch (tipo) {
                    case "HOTEL":
                        // HOTEL,codigo,nombre,ubicacion,precio,estrellas,servicioDesayuno
                        Alojamiento h = new Hotel(values[1], values[2], values[3], Double.parseDouble(values[4]),
                                Integer.parseInt(values[5]), Boolean.parseBoolean(values[6]));
                        alojamientos.add(h);
                        break;
                    case "APARTAMENTO":
                        // APARTAMENTO,codigo,nombre,ubicacion,precio,numHabitaciones,tieneParqueadero
                        Alojamiento ap = new Apartamento(values[1], values[2], values[3], Double.parseDouble(values[4]),
                                Integer.parseInt(values[5]), Boolean.parseBoolean(values[6]));
                        alojamientos.add(ap);
                        break;
                    case "CABANA":
                        // CABANA,codigo,nombre,ubicacion,precio,zona,capacidad
                        Alojamiento c = new Cabagna(values[1], values[2], values[3], Double.parseDouble(values[4]),
                                values[5], Integer.parseInt(values[6]));
                        alojamientos.add(c);
                        break;
                    default:
                        // ignorar o log
                        break;
                }
            }
        }
    }
    


    private void cargarReservasCSV(String ruta) throws IOException {
        File f = new File(ruta);
        if (!f.exists()) return; 
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line = br.readLine(); // encabezado
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    String idReserva = parts[0];
                    String clienteId = parts[1];
                    String alojamientoCodigo = parts[2];
                    LocalDate entrada = LocalDate.parse(parts[3]);
                    LocalDate salida = LocalDate.parse(parts[4]);
                    double total = Double.parseDouble(parts[5]);

            
                    }
                }
            }
        }
    }
