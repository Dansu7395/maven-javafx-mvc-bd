package com.uniajc.mvn.modelo;

import java.sql.DriverManager;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ConexionDatabase {

  // Variable para la conexión a la base de datos
  private static Connection connection = null;
  
  // Método para obtener la conexión a la base de datos
  public static Connection getConnection() throws SQLException {
    
    // Mensaje de intento de conexión
    System.out.println("Intentando conectar a la base de datos...");
    
    // Verificar si la conexión ya está establecida
    if (connection == null || connection.isClosed()) {

      // Leer configuración desde archivo
      Properties properties = new Properties();

      try {
        // Cargar el driver JDBC
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Cargar propiedades desde el archivo config.properties
        properties.load(new FileInputStream(new File("config.properties")));

        // Configurar los parámetros de conexión
        String url = properties.get("URL").toString();
        String username = properties.get("USERNAME").toString();
        String password = properties.get("PASSWORD").toString();

        // Establecer la conexión
        connection = DriverManager.getConnection(url, username, password);

        // Confirmar la conexión
        System.out.println("Conexión exitosa a la base de datos.");

        // Manejo de excepciones
      } catch (ClassNotFoundException e) {
        System.out.println("Error al cargar el driver JDBC: " + e.getMessage());
      } catch (SQLException e) {
        System.out.println("Error al conectar a la base de datos: " + e.getMessage());
      } catch (FileNotFoundException e) {
        e.printStackTrace();
      } catch (IOException e) {
        e.printStackTrace();
      }
    }
    return connection;
  }
}
