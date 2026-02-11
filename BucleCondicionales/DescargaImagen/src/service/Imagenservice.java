package service;

import factory.RepositoryFactory;
import model.Imagen;
import repository.ImagenRepository;

import java.util.ArrayList;
import java.util.List;

public class Imagenservice {
    //Dependencia hacia el repositorio encargado de descargar y guardar imagenes
    private final ImagenRepository repositorys;

    public Imagenservice(){
        //Se obtiene automaticamente la implementacion concreta desde una fabrica
        //Esto permite Cambiar la implementacion (Oracle,local,remota,mock,etc.)
        //sin modfificar el codigo del servicio
        this.repositorys = RepositoryFactory.getImagenRepository();
    }


    public List<Imagen> descargarVarias(String apiurl,String carapetaDestino,int cantidad){
        //Lista donde se iaran guardando las imagenes existosamente descargadas
        List<Imagen> imagenes = new ArrayList<>();
        //Bucle que repite la descarga 'cantidad' veces
        for (int i = 0; i < cantidad; i++) {
            //Mensjae informativo para el usuario
            System.out.println("Descarga imagen .."+ i + "de " + cantidad +"...");
            Imagen img = repositorys.descargaYGuardar(apiurl,carapetaDestino);
            if (img!=null){
                imagenes.add(img);
            }
        }
        return imagenes;
    }
}
