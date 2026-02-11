import config.OracleConnection;
import controller.ImagenController;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
     //Inicializar conexion sigleton
        OracleConnection.getInstance();

        //Configuracion general
        String apiUrl ="https://picsum.photos/300/200";
        String carpetaDestino ="imagenes_descargadas";

        //Leer cantidad desde console
        Scanner scanner = new Scanner(System.in);
        System.out.println("¿Cuantas imagenes quieres descargar?");
        int cantidad = scanner.nextInt();

        ImagenController controller = new ImagenController();
        controller.descargarVariasImgenes(apiUrl,carpetaDestino,cantidad);
    }
}