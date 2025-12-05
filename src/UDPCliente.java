import java.io.*;
import java.net.*;
import java.util.Scanner;

public class UDPCliente {
    private static final String IP_SERVIDOR = "localhost";
    private static final int PUERTO_SERVIDOR = 9876;
    private static final int TAMANO_BUFFER = 1024;

    public static void main(String args[]) throws Exception {
        DatagramSocket socketCliente = null;
        Scanner scanner = null;

        try {
            socketCliente = new DatagramSocket();
            InetAddress direccionIPServidor = InetAddress.getByName(IP_SERVIDOR);

            scanner = new Scanner(System.in);

            System.out.println("Cliente UDP: ");
            System.out.println("Ingresa la lista de palabras separadas por espacios:");
            String datosParaEnviar = scanner.nextLine().trim();

            if (datosParaEnviar.isEmpty()) {
                System.out.println("No se ingresaron palabras. Saliendo.");
                return;
            }

            System.out.println("Enviando palabras al servidor: " + datosParaEnviar);

            byte[] datosEnviados = datosParaEnviar.getBytes();
            DatagramPacket paqueteEnviado = new DatagramPacket(datosEnviados, datosEnviados.length, direccionIPServidor, PUERTO_SERVIDOR);

            socketCliente.send(paqueteEnviado);

            byte[] datosRecibidos = new byte[TAMANO_BUFFER];
            DatagramPacket paqueteRecibido = new DatagramPacket(datosRecibidos, datosRecibidos.length);

            System.out.println("Esperando respuesta del servidor...");

            socketCliente.receive(paqueteRecibido);

            String respuesta = new String(paqueteRecibido.getData(), 0, paqueteRecibido.getLength());
            System.out.println("\nRESPUESTA DEL SERVIDOR: ");
            System.out.println(respuesta);

        } catch (IOException e) {
            System.err.println("Error de red/IO: " + e.getMessage());
        } finally {
            if (scanner != null) {
                scanner.close();
            }
            if (socketCliente != null) {
                socketCliente.close();
                System.out.println("Cliente UDP cerrado.");
            }
        }
    }
}