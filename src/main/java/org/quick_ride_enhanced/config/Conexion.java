package org.quick_ride_enhanced.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/quickride";
    private static final String USUARIO = "kbastos";
    private static final String PASSWORD = "Cenfotec2022";

    public static Connection getConexion() {
        try{
            Connection conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexion establecida!");
            return conexion;
        }catch(SQLException e){
            System.out.println("Error al conectar con la base de datos");
            return null;
        }
    }

}