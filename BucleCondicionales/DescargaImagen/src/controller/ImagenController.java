package controller;

import model.Imagen;
import service.Imagenservice;

import java.util.List;

public class ImagenController {

    //Service que contiene la logica de negocio para descargar imagenes
    private final Imagenservice service;

    public ImagenController(){
        //Se crea una intancia del servicio
        //El controlador. No hace la logica, solo delega
        this.service = new Imagenservice();
    }

    public void descargarVariasImgenes(String apiurl,String carpetaDestino, int cantidad){
        //Se delega la logica de descarga al service
        List<Imagen> imagenes = service.descargarVarias(apiurl,carpetaDestino,cantidad);
            // Se muestra el total de imagenes descargadas
            System.out.println("Total imagenes descargadas " + imagenes.size());
            //Se imprime los datos de cada Imagen descargada
            //usando una referencia a metodo(::)
            imagenes.forEach(System.out::println);
    }
}
