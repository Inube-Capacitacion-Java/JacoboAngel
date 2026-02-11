package model;

import java.util.UUID;

public class Imagen {

    private String id;
    private String url;
    private String nombreArchivo;


   public Imagen (String url, String nombreArchivo){
       this.id = UUID.randomUUID().toString();
       this.url=url;
       this.nombreArchivo = nombreArchivo;
   }

    public String getId() {
        return id;
    }
    public String getUrl() {
        return url;
    }
    public String getNombreArchivo() {
        return nombreArchivo;
    }


    @Override
    public String toString() {
        return "Imagen{" +
                "id='" + id + '\'' +
                ", url='" + url + '\'' +
                ", nombreArchivo='" + nombreArchivo + '\'' +
                '}';
    }
}
