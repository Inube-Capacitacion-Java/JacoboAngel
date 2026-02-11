package repository;
import model.Imagen;
import repository.ImagenRepository;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import config.OracleConnection;

public class ImagenRepositoryImpl implements ImagenRepository {


   @Override
    public Imagen descargaYGuardar(String apiurl, String carpetaDestino ) {
     try {
         //Descargar imagen desde la API
         URL url = new URL(apiurl);
         //Abre la conexion HTTP
         HttpURLConnection connection = (HttpURLConnection) url.openConnection();
         //Define el metodo HTTP como GET (Descarga de datos)
         connection.setRequestMethod("GET");
         //Gnera un nombre unico para la imagen usando la hora actual del sisetma
         String nombreArchivo = "imagen_"+System.currentTimeMillis()+".jp";
         //Crea el archivo de destino donde guardara la imagen
         File destino = new File(carpetaDestino,nombreArchivo);
         // Si la carpeta no existe se crea Automaticamente
         if (!destino.getParentFile().exists()){
             destino.getParentFile().mkdir();
         }
         //Abre flujos de entrada/salida para copiar los datos de la red al disco
         try (InputStream in = connection.getInputStream();
              FileOutputStream out = new FileOutputStream(destino)){
             byte[] buffer = new byte[1024]; //Tamaño del bloque de lectura (1 kb)
             int bytesleidos;
             //lee los bytes de la conexion y los escribe en el archivo local

             while((bytesleidos = in.read(buffer))!=-1){
                 out.write(buffer, 0,bytesleidos);
             }
         }
         System.out.println("Imagen descargada: "+ destino.getAbsolutePath());
         //Crea un objeto imagen con los datos de la descarga
         Imagen imagen = new Imagen(apiurl,nombreArchivo);
         //guardar metadatos en la base de datos oracle
         guardarEnBase(imagen);

         return imagen;
     }catch (IOException e){
       System.err.println("Error al descargar imagen"+ e.getMessage());
       return  null;
     }
    }

    private void guardarEnBase(Imagen imagen){
        String sql = "INSERT INTO IMAGENES(ID,URL,NOMBRE_ARCHIVO)VALUES(?,?,?)";

        try(Connection conn= OracleConnection.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1,imagen.getId());
            ps.setString(2,imagen.getUrl());
            ps.setString(3, imagen.getNombreArchivo());

            ps.executeUpdate();

            System.out.println("Imagen guardada en oracle "+ imagen.getNombreArchivo());
        }catch (SQLException e){
            System.err.println("Error al guardar en oracle "+ e.getMessage());
        }
    }
}
