package config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class OracleConnection {

    // Instancia unica de la clase (Singleton)
    private static  OracleConnection instance;
    //Objeto Connection que representa la conexion activa con la base de datos
    private Connection connection;
    //Datos de configuracion de la conexion a Oracle
    private final String URL="jdbc:oracle:thin:@localhost:1521:xe";
    private final String USER="DevPython";
    private final String PASSWORD="admin123";


    private OracleConnection(){connect();}


    private void connect(){
        try {
            //Carga el controlador JDBC de Oracle
            Class.forName ("oracle.jdbc.driver.OracleDriver");
            // Establece la conexion con los datos definidos
            connection = DriverManager.getConnection (URL,USER,PASSWORD);
            System.out.println("Conexion Oracle establecida correctamente");
        }catch (ClassNotFoundException | SQLException e){
             //Muestra el error si ocurre algun problema con el driver
            System.err.println("error al conectar con oracle "+e.getMessage());
        }
    }

    public  static OracleConnection getInstance(){
        if (instance==null){
            synchronized (OracleConnection.class){
                if (instance==null){
                    instance = new OracleConnection();
                }
            }
        }
        return instance;
    }

    public Connection getConnection(){
        try{
            if (connection == null || connection.isClosed()){
                System.out.println("Reconectando a oracle...");
                connect();
            }
        }catch (SQLException e){
            System.out.println("Error verificado la conexion"+e.getMessage());
            connect();
        }
        return  connection;
    }
}
