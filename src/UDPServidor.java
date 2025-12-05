import java.io.*;
import java.net.*;

public class UDPServidor {
    private static final int PUERTO_SERVIDOR = 9876;
    private static final int TAMANO_BUFFER = 1024;

    public static void main(String args[]) throws Exception {
        DatagramSocket socketServidor = null;

        try {
            socketServidor = new DatagramSocket(PUERTO_SERVIDOR);
            System.out.println("Servidor UDP iniciado en el puerto " + PUERTO_SERVIDOR + "...");

            byte[] datosRecibidos = new byte[TAMANO_BUFFER];

            while (true) {
                DatagramPacket paqueteRecibido = new DatagramPacket(datosRecibidos, datosRecibidos.length);

                socketServidor.receive(paqueteRecibido);

                String palabrasStr = new String(paqueteRecibido.getData(), 0, paqueteRecibido.getLength()).trim();
                InetAddress direccionIPCliente = paqueteRecibido.getAddress();
                int puertoCliente = paqueteRecibido.getPort();

                System.out.println("\nRecibido de " + direccionIPCliente.getHostAddress() + ":" + puertoCliente);
                System.out.println("Palabras recibidas: " + palabrasStr);

                String respuesta = encontrarPalabraMasLarga(palabrasStr);

                byte[] datosEnviados = respuesta.getBytes();

                DatagramPacket paqueteRespuesta = new DatagramPacket(datosEnviados, datosEnviados.length, direccionIPCliente, puertoCliente);
                socketServidor.send(paqueteRespuesta);

                System.out.println("Respuesta enviada: " + respuesta);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (socketServidor != null) {
                socketServidor.close();
                System.out.println("Servidor UDP cerrado.");
            }
        }
    }

    private static String encontrarPalabraMasLarga(String palabrasStr) {
        if (palabrasStr == null || palabrasStr.isEmpty()) {
            return "No se recibieron palabras.";
        }

        String[] palabras = palabrasStr.split("\\s+");

        if (palabras.length == 0 || (palabras.length == 1 && palabras[0].isEmpty())) {
            return "No se encontraron palabras válidas.";
        }

        String palabraMasLarga = "";
        int longitudMaxima = 0;

        for (String palabra : palabras) {
            if (palabra.length() > longitudMaxima) {
                longitudMaxima = palabra.length();
                palabraMasLarga = palabra;
            }
        }

        if (palabraMasLarga.isEmpty()) {
            return "No se encontraron palabras válidas.";
        }

        return "Palabra más larga: " + palabraMasLarga + " (Longitud: " + longitudMaxima + ")";
    }
}