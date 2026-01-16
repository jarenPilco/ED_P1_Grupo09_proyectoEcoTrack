/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
/**
 *
 * @author USER
 */
public class Loggin {
    private Stage stage;
    private boolean autentic= false;
    private String rolSelect="";
    public boolean mostrar(){
        stage = new Stage();
        stage.setTitle("EcoTrackApp-LOGGIN");
        VBox root = new VBox(15);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #2c3e50;");
        
        Label lblTitle= new Label("Welcome to EcoTrackApp");
        lblTitle.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");
        
        TextField txtUser = new TextField();
        txtUser.setPromptText("USUARIO");
        
        PasswordField txtPss = new PasswordField();
        txtPss.setPromptText("CONTRASEÑA");
        
        ComboBox<String> comboRoles = new ComboBox<>(FXCollections.observableArrayList("Administrador","Supervisor","Operador"));
        
        Button btnLogin = new Button("Entrar");
        btnLogin.setMaxWidth(Double.MAX_VALUE);
        btnLogin.setStyle("-6x-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold;");
        
        
        btnLogin.setOnAction(e ->{
            String rol = comboRoles.getValue();
            String user = txtUser.getText();
            String pass = txtPss.getText();
            if(rol==null){
                mostrarAlerta("ERROR", "SELECCIONA UN ROL");
                return;
            }
            
            if(validarCredenciales(rol,user,pass)){
                this.autentic=true;
                this.rolSelect=rol;
                stage.close();
            }else{
                mostrarAlerta("ACCESO DENEGADO","CREDENCIALES INCORRECTAS");
            }
        });
        
        root.getChildren().addAll(lblTitle,comboRoles,txtUser,txtPss, btnLogin);
        
        Scene scene= new Scene(root,350,320);
        stage.setScene(scene);
        stage.showAndWait();
        return autentic;
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private boolean validarCredenciales(String rol, String user, String pass) {
        if(rol.equals("Administrador")&& user.equals("admin")&& pass.equals("1234")) return true;
        if(rol.equals("Supervisor")&& user.equals("super")&& pass.equals("5678")) return true;
        if(rol.equals("Operador")&& user.equals("op1")&& pass.equals("0000")) return true;
        return false;
    }

    public Stage getStage() {
        return stage;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public boolean isAutentic() {
        return autentic;
    }

    public void setAutentic(boolean autentic) {
        this.autentic = autentic;
    }

    public String getRolSelect() {
        return rolSelect;
    }

    public void setRolSelect(String rolSelect) {
        this.rolSelect = rolSelect;
    }
    
}
