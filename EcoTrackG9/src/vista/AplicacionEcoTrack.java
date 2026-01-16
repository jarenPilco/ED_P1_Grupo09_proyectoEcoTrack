/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import javafx.stage.Stage;

public class AplicacionEcoTrack extends Application {
    @Override
    public void start(Stage stage) {
        Loggin login = new Loggin();
        if(login.mostrar()){
            //login exitoso
            String rol = login.getRolSelect();
            UIEcoTrack ui = new UIEcoTrack();
            
            //layout principal
            BorderPane root= new BorderPane();
            root.setTop(ui.crearMenuBar());
            
            //pestañas de los roles
            TabPane tabP = new TabPane();
            tabP.getTabs().add(ui.crearTabResiduos());
            //LOGICA PARA QUE SOLO ADMINS Y SUPERVISORES PUEDAN VER LAS RUTAS DE RECOLECCION
            if(rol.equals("Administrador")|| rol.equals("Supervisor")){
                tabP.getTabs().add(ui.crearTabRutas());
                tabP.getTabs().add(ui.crearTabReciclaje());
            }
            
            //LOGICA PARA QUE SOLO EL ADMIN PUEDA VER LAS ESTADISTICAS GLOBALES
            if(rol.equals("Administrador")){
                tabP.getTabs().add(ui.crearTabEstadisticas());
                
            }
            //logica para el operafor
            if(rol.equals("Operador")){
                tabP.getTabs().add(ui.crearTabRutas());
            }
            
            root.setCenter(tabP);
            
            Scene scene= new Scene(root, 1000,700);
            stage.setTitle("EcoTrack - Sistema de Gestion ("+rol+")");
            stage.setScene(scene);
            stage.setMinWidth(800);
            stage.setMinHeight(600);
            stage.show();
        }else{
            System.out.println("Acceso cancelado");
            System.exit(0);
        }
        
    }

    /**
     * Método principal para ejecutar la aplicación
     */
    public static void main(String[] args) {
        launch(args);
    }

    
}
