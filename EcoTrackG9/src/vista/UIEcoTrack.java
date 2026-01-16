/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;
import controller.*;
import Model.*;
import Model.Comparadores.*;
import Model.Estructuras.*;
import util.*;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.*;
/**
 *
 * @author USER
 */
public class UIEcoTrack {
     private BorderPane root;
    private ListaCircular<Residuo> listaResiduos;
    private ColaPrioridad<Vehiculo> colaVehiculos;
    private Pila<Residuo> pilaReciclaje;
    private MapEstadisticas<String, Double> estadisticas;
    
    // Controladores
    private GestorDeResiduo gestorResiduos;
    private GestorDeRutas gestorRutas;
    private GestorDeReciclaje gestorReciclaje;
    private GestorDeDatos gestorDatos;
    
    // Componentes de la interfaz
    private TableView<Residuo> tablaResiduos;
    private ObservableList<Residuo> datosResiduos;
    private ComboBox<String> comboOrdenamiento;
    private TextArea areaEstadisticas;
    private ListView<String> listaVehiculos;
    private ListView<String> listaReciclaje;
    
    // Agrega esta variable para el ID de zona
    private int zonaIdCounter = 1;

    public UIEcoTrack() {
        inicializarEstructuras();
        crearInterfaz();
        configurarEventos();
        cargarDatosIniciales();
    }

    /**
     * Inicializa las estructuras de datos y controladores
     */
    private void inicializarEstructuras() {
        listaResiduos = new ListaCircular<>();
        pilaReciclaje = new Pila<>();
        estadisticas = new MapEstadisticas<>();

        // Crear comparador para vehículos (por prioridad de zona)
        Comparator<Vehiculo> comparadorVehiculos = (v1, v2) -> {
            if (v1.getZonaAsignada() == null && v2.getZonaAsignada() == null) return 0;
            if (v1.getZonaAsignada() == null) return 1;
            if (v2.getZonaAsignada() == null) return -1;
            return Integer.compare(v2.getZonaAsignada().getPrioridad(), 
                                 v1.getZonaAsignada().getPrioridad());
        };

        colaVehiculos = new ColaPrioridad<>(new ComparadorPorPrioridad());
        gestorResiduos = new GestorDeResiduo(listaResiduos);
        gestorRutas = new GestorDeRutas(colaVehiculos);
        gestorReciclaje = new GestorDeReciclaje(pilaReciclaje);
        gestorDatos = new GestorDeDatos();

        datosResiduos = FXCollections.observableArrayList();
    }

    /**
     * Crea la interfaz gráfica principal
     */
    public void crearInterfaz() {
        root = new BorderPane();
        root.setPadding(new Insets(10));

        // Barra superior con menú
        MenuBar menuBar = crearMenuBar();
        root.setTop(menuBar);

        // Panel central con pestañas
        TabPane tabPane = new TabPane();
        
        Tab tabResiduos = crearTabResiduos();
        Tab tabRutas = crearTabRutas();
        Tab tabReciclaje = crearTabReciclaje();
        Tab tabEstadisticas = crearTabEstadisticas();
        
        tabPane.getTabs().addAll(tabResiduos, tabRutas, tabReciclaje, tabEstadisticas);
        
        root.setCenter(tabPane);
    }

    /**
     * Crea la barra de menú
     */
public MenuBar crearMenuBar() {
        MenuBar menuBar = new MenuBar();
        
        Menu menuArchivo = new Menu("Archivo");
        MenuItem itemGuardar = new MenuItem("Guardar los Datos");
        MenuItem itemCargar = new MenuItem("Cargar los Datos");
        MenuItem itemSalir = new MenuItem("Salir");
        
        itemGuardar.setOnAction(e -> guardarDatos());
        itemCargar.setOnAction(e -> cargarDatos());
        itemSalir.setOnAction(e -> System.exit(0));
        
        menuArchivo.getItems().addAll(itemGuardar, itemCargar, new SeparatorMenuItem(), itemSalir);
        menuBar.getMenus().add(menuArchivo);
        
        return menuBar;
    }

    /**
     * Crea la pestaña de gestión de residuos
     */
    public Tab crearTabResiduos() {
        Tab tab = new Tab("Inventario de Materiales");
        
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(10));
        
        // Panel de botones
        HBox hboxBotones = new HBox(10);
        hboxBotones.setAlignment(Pos.CENTER);
        Button btnRegistrar = new Button("Ingresar nueva carga");
        Button btnOrdenar = new Button("Clasificar inventario");
        estilarBoton(btnRegistrar, "#2ecc71"); 
        estilarBoton(btnOrdenar, "#3498db");   
        comboOrdenamiento = new ComboBox<>();
        comboOrdenamiento.getItems().addAll("Por Peso", "Por Tipo", "Por Prioridad");
        comboOrdenamiento.setValue("Por Peso");
        
        btnRegistrar.setOnAction(e -> abrirVentanaRegistro());
        btnOrdenar.setOnAction(e -> ordenarResiduos());
        
        hboxBotones.getChildren().addAll(btnRegistrar, btnOrdenar, comboOrdenamiento);
        
        // Tabla de residuos
        tablaResiduos = new TableView<>();
        tablaResiduos.setStyle("-fx-control-inner-background: white; -fx-background-color: white; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 1);");
        tablaResiduos.setItems(datosResiduos);
        
        tablaResiduos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY); 
        tablaResiduos.setFixedCellSize(35); 
        tablaResiduos.setPlaceholder(new Label("Esperando carga..."));
        
        TableColumn<Residuo, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        
        TableColumn<Residuo, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        
        TableColumn<Residuo, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        
        TableColumn<Residuo, Double> colPeso = new TableColumn<>("Peso (kg)");
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
        
        TableColumn<Residuo, String> colZona = new TableColumn<>("Zona");
        colZona.setCellValueFactory(cell -> {
            Zona zona = cell.getValue().getZona();
            return new javafx.beans.property.SimpleStringProperty(
                zona != null ? zona.getNombre() : "N/A");
        });
        
        TableColumn<Residuo, Integer> colPrioridad = new TableColumn<>("Prioridad");
        colPrioridad.setCellValueFactory(new PropertyValueFactory<>("priorityAmbiental"));
        
        tablaResiduos.getColumns().addAll(colId, colNombre, colTipo, colPeso, colZona, colPrioridad);
        
        vbox.getChildren().addAll(hboxBotones, tablaResiduos);
        
        tab.setContent(vbox);
        return tab;
    }

    /**
     * Crea la pestaña de gestión de rutas
     */
    public Tab crearTabRutas() {
        Tab tab = new Tab("Logistica de Flota");
        
        VBox vbox = new VBox(10);
        
        vbox.setPadding(new Insets(10));
        
        HBox hboxBotones = new HBox(10);
        hboxBotones.setAlignment(Pos.CENTER);
        Button btnDespachar = new Button("Iniciar ruta de Recolección");
        Button btnAgregarVehiculo = new Button("Registrar unidad de transporte");
        estilarBoton(btnDespachar, "#e74c3c"); 
        estilarBoton(btnAgregarVehiculo, "#f39c12");   
        btnDespachar.setOnAction(e -> despacharVehiculo());
        btnAgregarVehiculo.setOnAction(e -> agregarVehiculo());
        
        hboxBotones.getChildren().addAll(btnDespachar, btnAgregarVehiculo);
        
        listaVehiculos = new ListView<>();
        listaVehiculos.setPrefHeight(400);
        listaVehiculos.setStyle("-fx-control-inner-background: #fdfefe; -fx-font-family: 'Consolas'; -fx-border-color: #bdc3c7;");
        vbox.getChildren().addAll(hboxBotones, listaVehiculos);
        
        tab.setContent(vbox);
        return tab;
    }

    /**
     * Crea la pestaña de centro de reciclaje
     */
    public Tab crearTabReciclaje() {
        Tab tab = new Tab("Planta de Tratamiento");
        
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(10));
        
        HBox hboxBotones = new HBox(10);
        hboxBotones.setAlignment(Pos.CENTER);
        Button btnProcesar = new Button("Ejecutar Procedimiento");
        Button btnEnviarAReciclaje = new Button("Transferir a Planta");
        estilarBoton(btnProcesar, "#9b59b6"); 
        estilarBoton(btnEnviarAReciclaje, "#34495e");
        btnProcesar.setOnAction(e -> procesarResiduo());
        btnEnviarAReciclaje.setOnAction(e -> enviarAReciclaje());
        
        hboxBotones.getChildren().addAll(btnProcesar, btnEnviarAReciclaje);
        
        listaReciclaje = new ListView<>();
        listaReciclaje.setPrefHeight(400);
        
        vbox.getChildren().addAll(hboxBotones, listaReciclaje);
        
        tab.setContent(vbox);
        return tab;
    }

    /**
     * Crea la pestaña de estadísticas
     */
    public Tab crearTabEstadisticas() {
        Tab tab = new Tab("Estadísticas");
        
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(10));
        vbox.setAlignment(Pos.TOP_CENTER);
        Button btnActualizar = new Button("Generar Reporte en Tiempo Real");
        btnActualizar.setOnAction(e -> actualizarEstadisticas());
        
        areaEstadisticas = new TextArea();
        areaEstadisticas.setEditable(false);
        areaEstadisticas.setPrefRowCount(20);
        
        vbox.getChildren().addAll(btnActualizar, areaEstadisticas);
        
        tab.setContent(vbox);
        return tab;
    }

    /**
     * Configura los eventos de la interfaz
     */
    public void configurarEventos() {
        // Los eventos ya están configurados en los métodos de creación
    }

    /**
     * Abre una ventana para registrar un nuevo residuo
     */
    public void abrirVentanaRegistro() {
        Stage ventanaRegistro = new Stage();
        ventanaRegistro.setTitle("Registrar Nuevo Residuo");
        
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(20));
        
        TextField txtId = new TextField("R" + (listaResiduos.obtenerTamano() + 1));
        TextField txtNombre = new TextField();
        ComboBox<String> comboTipo = new ComboBox<>();
        comboTipo.getItems().addAll(ConstantesUsadas.TIPOS_RESIDUO);
        comboTipo.setValue("plástico");
        TextField txtPeso = new TextField();
        ComboBox<String> comboZona = new ComboBox<>();
        comboZona.getItems().addAll(ConstantesUsadas.ZONAS_PREDEFINIDAS);
        comboZona.setValue("Centro");
        TextField txtPrioridad = new TextField("3");
        
        vbox.getChildren().addAll(
            new Label("ID:"), txtId,
            new Label("Nombre:"), txtNombre,
            new Label("Tipo:"), comboTipo,
            new Label("Peso (kg):"), txtPeso,
            new Label("Zona:"), comboZona,
            new Label("Prioridad Ambiental (1-5):"), txtPrioridad
        );
        
        Button btnGuardar = new Button("Guardar");
        btnGuardar.setOnAction(e -> {
            try {
                String id = txtId.getText();
                String nombre = txtNombre.getText();
                String tipo = comboTipo.getValue();
                double peso = Double.parseDouble(txtPeso.getText());
                String nombreZona = comboZona.getValue();
                int prioridad = Integer.parseInt(txtPrioridad.getText());
                
                if (nombre.isEmpty() || tipo == null || peso <= 0 || prioridad < 1 || prioridad > 5) {
                    mostrarError("Por favor complete todos los campos correctamente");
                    return;
                }
                
                // Crear zona (si no existe, asignar valores por defecto)
                Zona zona = new Zona("Z" + zonaIdCounter++, nombreZona);
                zona.setpPendiente(peso); // El peso del residuo como pendiente inicial
                
                Residuo residuo = new Residuo(id, nombre, tipo, peso, LocalDate.now(), zona, prioridad);
                
                gestorResiduos.registrarResiduo(residuo);
                actualizarTablaResiduos();
                ventanaRegistro.close();
            } catch (NumberFormatException ex) {
                mostrarError("Por favor ingrese valores numéricos válidos para peso y prioridad");
            } catch (Exception ex) {
                mostrarError("Error al registrar residuo: " + ex.getMessage());
            }
        });
        
        vbox.getChildren().add(btnGuardar);
        
        ventanaRegistro.setScene(new javafx.scene.Scene(vbox, 400, 500));
        ventanaRegistro.show();
    }

    /**
     * Ordena los residuos según el criterio seleccionado
     */
    public void ordenarResiduos() {
        String criterio = comboOrdenamiento.getValue();
        Comparator<Residuo> comparador;
        
        switch (criterio) {
            case "Por Peso":
                comparador = new ComparadorPorPeso();
                break;
            case "Por Tipo":
                comparador = new ComparadorPorTipo();
                break;
            case "Por Prioridad":
                comparador = new ComparadorResiduoPrioridad();                
                break;
            default:
                comparador = new ComparadorPorPeso();
        }
        
        gestorResiduos.ordenar(comparador);
        actualizarTablaResiduos();
    }

    /**
     * Actualiza la tabla de residuos
     */
    public void actualizarTablaResiduos() {
        datosResiduos.clear();
        List<Residuo> residuos = gestorResiduos.obtenerTodosResiduos();
        datosResiduos.addAll(residuos);
    }

    /**
     * Despacha un vehículo
     */
    public void despacharVehiculo() {
    Vehiculo vehiculo = gestorRutas.despachar(); 
    
    if (vehiculo != null) {
        String nombreZona = vehiculo.getZonaAsignada().getNombre();
        
        var iterador = listaResiduos.iterador(); 
        boolean encontro = false;
        while(iterador.tieneSiguiente()){
            Residuo r = iterador.siguiente();
            if(r.getZona().getNombre().equals(nombreZona)) {
                gestorReciclaje.apilarResiduo(r);
                encontro = true;
            }
        }
        
        if(encontro) {
            mostrarInfo("Vehículo " + vehiculo.getIdVehiculo() + " recogió residuos de " + nombreZona);
            actualizarListaReciclaje(); 
        } else {
            mostrarInfo("Vehículo fue a " + nombreZona + " pero no había basura.");
        }
        actualizarListaVehiculos();
    } else {
        mostrarInfo("No hay vehículos disponibles.");
    }
}

    /**
     * Agrega un vehículo a la cola
     */
public void agregarVehiculo() {
    TextInputDialog dialog = new TextInputDialog("V" + (colaVehiculos.obtenerTamano() + 1));
    dialog.setTitle("Agregar Vehículo");
    dialog.setHeaderText("Ingrese el ID del vehículo");
    dialog.setContentText("ID:");
    
    dialog.showAndWait().ifPresent(id -> {
        if (!id.isEmpty()) {
            Zona zonaRefuerzo = new Zona("Z_CEN", "Centro"); 
            Vehiculo vehiculo = new Vehiculo(id, ConstantesUsadas.MAX_CAPACIDAD_VEHICULO);
            vehiculo.setZonaAsignada(zonaRefuerzo); 
            gestorRutas.agregarVehiculo(vehiculo);
            actualizarListaVehiculos();
        }
    });
}
    /**
     * Actualiza la lista de vehículos
     */
    public void actualizarListaVehiculos() {
        listaVehiculos.getItems().clear();
        
        // Mostrar solo el próximo vehículo a despachar (más simple)
        Vehiculo proximo = gestorRutas.obtenerSiguiente();
        if (proximo != null) {
            listaVehiculos.getItems().add("Próximo a despachar: " + proximo.toString());
            listaVehiculos.getItems().add("Vehículos en cola: " + gestorRutas.obtenerCantidadVehiculos());
        } else {
            listaVehiculos.getItems().add("No hay vehículos en la cola");
        }
    }

    /**
     * Procesa un residuo del centro de reciclaje
     */
    public void procesarResiduo() {
        Residuo residuo = gestorReciclaje.procesarResiduo();
        if (residuo != null) {
            mostrarInfo("Residuo procesado: " + residuo.getNombre());
            actualizarListaReciclaje();
            actualizarEstadisticas();
        } else {
            mostrarInfo("No hay residuos para procesar");
        }
    }

    
     //Envía un residuo al centro de reciclaje
     
    public void enviarAReciclaje() {
        Residuo seleccionado = tablaResiduos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            gestorReciclaje.apilarResiduo(seleccionado);
            mostrarInfo("Residuo enviado al centro de reciclaje: " + seleccionado.getNombre());
            actualizarListaReciclaje();
        } else {
            mostrarError("Seleccione un residuo de la tabla primero");
        }
    }

    
     //Actualiza la lista de reciclaje
     
   private void actualizarListaReciclaje() {
        listaReciclaje.getItems().clear();
        //funcionalidad extra ventana emergente por capacidad critica
        int cantidadActual = gestorReciclaje.obtenerCantidadResiduos();
        int UMBRAL_CRITICO = 5; 
        
        if (cantidadActual >= UMBRAL_CRITICO) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("⚠️ SISTEMA DE SEGURIDAD");
            alerta.setHeaderText("¡CAPACIDAD CRÍTICA SUPERADA!");
            alerta.setContentText("La Planta de Tratamiento tiene " + cantidadActual + " lotes acumulados.\n\n" +
                                  "PROTOCOLOS ACTIVADOS:\n" +
                                  "1. Detenga la recepción .\n" +
                                  "2. Procese residuos inmediatamente.");
          
            alerta.show(); 
        }

        Residuo proximo = gestorReciclaje.verSiguiente(); 
        
        if (proximo != null) {
            StringBuilder sb = new StringBuilder();
            
            sb.append("================================\n");
            sb.append("   >>> PRÓXIMO A PROCESAR <<<\n");
            sb.append("================================\n");
            sb.append("ID LOTE:         ").append(proximo.getId()).append("\n");
            sb.append("MATERIAL:        ").append(proximo.getNombre()).append("\n");
            sb.append("CATEGORÍA:       ").append(proximo.getTipo().toUpperCase()).append("\n");
            sb.append("PESO NETO:       ").append(proximo.getPeso()).append(" kg\n");
            
            String origen = (proximo.getZona() != null) ? proximo.getZona().getNombre() : "Desconocido";
            sb.append("ORIGEN:          ").append(origen).append("\n");
            sb.append("--------------------------------");

            listaReciclaje.getItems().add(sb.toString());
            
            listaReciclaje.getItems().add("\n[ESTADO DE PLANTA]");
            String estado = (cantidadActual >= UMBRAL_CRITICO) ? " (CRÍTICO ⚠️)" : " (Operativo)";
            listaReciclaje.getItems().add("Lotes pendientes: " + cantidadActual + estado);
            
        } else {
            listaReciclaje.getItems().add("================================");
            listaReciclaje.getItems().add("   NO HAY RESIDUOS EN EL CENTRO");
            listaReciclaje.getItems().add("================================");
        }
    }


    
    //Actualiza las estadísticas
     
public void actualizarEstadisticas() {
        estadisticas = new MapEstadisticas<>();

StringBuilder sb = new StringBuilder();
    
    sb.append("=========================================\n");
    sb.append("   REPORTE DE OPERACIONES LOGÍSTICAS\n");
    sb.append("=========================================\n\n");


    int totalResiduos = listaResiduos.obtenerTamano();
    int residuosReciclaje = pilaReciclaje.obtenerTamano();
    int vehiculosDisponibles = colaVehiculos.obtenerTamano();
    
    // Guardamos en el mapa (lógica original)
    estadisticas.put("total_residuos", (double) totalResiduos);
    estadisticas.put("residuos_reciclaje", (double) residuosReciclaje);
    estadisticas.put("vehiculos_disponibles", (double) vehiculosDisponibles);

    sb.append("[>] ESTADO DE PLANTA\n");
    sb.append(String.format("   • Carga en Inventario:   %d unidades\n", totalResiduos));
    sb.append(String.format("   • En Procesamiento:      %d unidades\n", residuosReciclaje));
    sb.append(String.format("   • Flota Disponible:      %d vehículos\n", vehiculosDisponibles));
    sb.append("\n-----------------------------------------\n");

    sb.append("[>] DESGLOSE POR CATEGORÍA\n");
    for (String tipo : ConstantesUsadas.TIPOS_RESIDUO) {
        int count = 0;
        double pesoTotal = 0;

        var iterador = listaResiduos.iterador();
        while (iterador.tieneSiguiente()) {
            Residuo r = iterador.siguiente();
            if (r.getTipo().equals(tipo)) {
                count++;
                pesoTotal += r.getPeso();
            }
        }

        if (count > 0) {
            estadisticas.put("cantidad_" + tipo, (double) count);
            estadisticas.put("peso_" + tipo, pesoTotal);

            sb.append(String.format("   • %-12s | %2d und. | %6.1f kg\n", tipo.toUpperCase(), count, pesoTotal));
        }
    }
    sb.append("\n-----------------------------------------\n");

    sb.append("[>] ANÁLISIS DE EFICIENCIA (UTILIDAD)\n");
    for (String zonaNombre : ConstantesUsadas.ZONAS_PREDEFINIDAS) {
        double pPendiente = 0;
        double pRecolectado = 0; 

        var iterador = listaResiduos.iterador();
        while (iterador.tieneSiguiente()) {
            Residuo r = iterador.siguiente();
            if (r.getZona() != null && r.getZona().getNombre().equals(zonaNombre)) {
                pPendiente += r.getPeso();
            }
        }

        double utilidad = pRecolectado - pPendiente;
        estadisticas.put("utilidad_" + zonaNombre, utilidad);

        sb.append(String.format("\n   [%s]\n", zonaNombre.toUpperCase()));
        sb.append(String.format("     - Pendiente:    %6.1f kg\n", pPendiente));
        sb.append(String.format("     - Recolectado:  %6.1f kg\n", pRecolectado));
        
        String flecha = (utilidad >= 0) ? "UP" : "DOWN";
        sb.append(String.format("     -> BALANCE:     %6.1f (%s)\n", utilidad, flecha));
    }
    sb.append("\n=========================================\n");
    sb.append("Generado: ").append(java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss")));

    areaEstadisticas.setText(sb.toString());
        // Guardar estadísticas en archivo de texto
        gestorDatos.guardarTexto(sb.toString(), ConstantesUsadas.ARCHIVO_ESTADISTICAS);
    }

    
    //Carga datos iniciales de ejemplo
    
    public void cargarDatosIniciales() {
        // Crear algunas zonas de ejemplo
        Zona zona1 = new Zona("Z001", "Centro");
        zona1.setpPendiente(100.0);
        zona1.setpRecolectado(65.0);
        zona1.calculateUtilidad();
        
        Zona zona2 = new Zona("Z002", "Norte");
        zona2.setpPendiente(270.0);
        zona2.setpRecolectado(80.0);
        zona2.calculateUtilidad();
        
        // Crear algunos residuos de ejemplo
        Residuo r1 = new Residuo("A01", "Madera", "organico", 20.5, 
                                 LocalDate.now(), zona1, 5);
        Residuo r2 = new Residuo("A02", "Papel higienico", "papel", 17.0, 
                                 LocalDate.now(), zona2, 3);
        Residuo r3 = new Residuo("A03", "botella de vidrio", "vidrio", 29.0, 
                                 LocalDate.now(), zona1, 7);
        
        gestorResiduos.registrarResiduo(r1);
        gestorResiduos.registrarResiduo(r2);
        gestorResiduos.registrarResiduo(r3);
        
        // Crear vehículos de ejemplo
        Vehiculo v1 = new Vehiculo("V001", ConstantesUsadas.MAX_CAPACIDAD_VEHICULO);
        v1.setZonaAsignada(zona1);
        gestorRutas.agregarVehiculo(v1);
        
        Vehiculo v2 = new Vehiculo("V002", ConstantesUsadas.MAX_CAPACIDAD_VEHICULO);
        v2.setZonaAsignada(zona2);
        gestorRutas.agregarVehiculo(v2);
        
        actualizarTablaResiduos();
        actualizarListaVehiculos();
        actualizarEstadisticas();
    }

    
     //Guarda los datos del sistema
     
    public void guardarDatos() {
        try {
            // Crear el estado del sistema
            SistemaStatus estado = new SistemaStatus(
                listaResiduos,
                colaVehiculos,
                pilaReciclaje,
                estadisticas
            );
            
            gestorDatos.guardar(estado, ConstantesUsadas.ARCHIVO_DATOS);
            mostrarInfo("Datos guardados exitosamente en " + ConstantesUsadas.ARCHIVO_DATOS);
        } catch (Exception e) {
            mostrarError("Error al guardar datos: " + e.getMessage());
        }
    }

    
     //Carga los datos del sistema
     
    public void cargarDatos() {
        try {
            Object datos = gestorDatos.cargar(ConstantesUsadas.ARCHIVO_DATOS);
            
            if (datos == null) {
                mostrarInfo("No se encontraron datos guardados. Se usarán datos iniciales.");
                return;
            }
            
            if (datos instanceof SistemaStatus) {
                SistemaStatus estado = (SistemaStatus) datos;
                
                // Restaurar todas las estructuras
                listaResiduos = estado.getListaResiduos();
                colaVehiculos = estado.getColaVehiculos();
                pilaReciclaje = estado.getPilaReciclaje();
                estadisticas = estado.getEstadisticas();
                
                // Recrear controladores
                gestorResiduos = new GestorDeResiduo(listaResiduos);
                gestorRutas = new GestorDeRutas(colaVehiculos);
                gestorReciclaje = new GestorDeReciclaje(pilaReciclaje);
                
                // Actualizar interfaz
                actualizarTablaResiduos();
                actualizarListaVehiculos();
                actualizarListaReciclaje();
                actualizarEstadisticas();
                
                mostrarInfo("Datos cargados exitosamente desde " + ConstantesUsadas.ARCHIVO_DATOS);
            } else {
                mostrarError("El archivo no contiene datos válidos del sistema");
            }
        } catch (Exception e) {
            mostrarError("Error al cargar datos: " + e.getMessage());
        }
    }

    /**
     * Muestra información al usuario
     */
    public void mostrarInfo(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Información");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    /**
     * Muestra un error al usuario
     */
    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    /**
     * Muestra información acerca de la aplicación
     */
    private void mostrarAcercaDe() {
      Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sistema Logístico v1.0"); // Título nuevo
        alert.setHeaderText("Plataforma de Gestión Ambiental Inteligente");
        alert.setContentText("Sistema inteligente para la gestión eficiente de residuos urbanos.\n" +
                           "Desarrollado para el curso de Estructuras de Datos.\n\n" +
                           "Estructuras implementadas:\n" +
                           "- Lista Circular Propia\n" +
                           "- Pila LIFO Propia\n" +
                           "- Cola de Prioridad Propia\n" +
                           "- Mapa de Estadísticas Propio\n" +
                           "- 3 Comparadores diferentes");
        alert.showAndWait();
    }

    /**
     * Retorna el panel raíz de la interfaz
     */
    public BorderPane getRoot() {
        return root;
    }

private void estilarBoton(Button btn, String colorHex) {
    btn.setStyle(
        "-fx-background-color: " + colorHex + "; " +
        "-fx-text-fill: white; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 13px; " +
        "-fx-background-radius: 15; " + 
        "-fx-cursor: hand;"
    );
        btn.setOnMouseEntered(e -> btn.setScaleX(1.05));
    btn.setOnMouseEntered(e -> btn.setScaleY(1.05));
    btn.setOnMouseExited(e -> btn.setScaleX(1.0));
    btn.setOnMouseExited(e -> btn.setScaleY(1.0));
}
}
