/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/module-info.java to edit this template
 */

module EcoTrackG9 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;

    exports vista; 
    
    exports Model;
    exports Model.Estructuras;
    exports Model.Comparadores;
    exports Model.Interfaces;
    exports controller;
    exports util;

    opens vista to javafx.graphics, javafx.fxml;
}