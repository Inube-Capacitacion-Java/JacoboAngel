package repository;

import model.Imagen;

public interface ImagenRepository {


    Imagen descargaYGuardar(String ApiURL, String CarpetaDestino);



}
