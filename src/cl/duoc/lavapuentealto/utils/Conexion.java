package cl.duoc.lavapuentealto.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    private Connection cone ;

    public Connection getCone() {
        return cone;
    }
    public Conexion(){
        try{
            String url ="jdbc:mysql://localhost:3306/lavapuentealto";
            String user = "root";
            String password ="";
            cone= DriverManager.getConnection(url,user,password);

        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }
    }
}
