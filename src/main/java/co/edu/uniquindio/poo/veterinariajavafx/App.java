//package co.edu.uniquindio.poo.veterinariajavafx.viewcontroller;

//import javafx.application.Application;
//import javafx.fxml.FXMLLoader;
//import javafx.scene.Scene;
//import javafx.scene.layout.AnchorPane;
//import javafx.stage.Stage;

//import java.io.IOException;

//public class App {
//}

package co.edu.uniquindio.poo.veterinariajavafx;


import co.edu.uniquindio.poo.veterinariajavafx.model.Mascota;
import co.edu.uniquindio.poo.veterinariajavafx.model.Veterinaria;
import co.edu.uniquindio.poo.veterinariajavafx.viewcontroller.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;


import java.io.IOException;


public class App extends Application {


    private Stage primaryStage;
    public static Veterinaria veterinaria = new Veterinaria("UQ", "1234");

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Gestion de Mascotas");
        openViewPrincipal();
    }


    private void openViewPrincipal() {
        inicializarData();
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(App.class.getResource("primary.fxml"));
            javafx.scene.layout.VBox rootLayout = (javafx.scene.layout.VBox) loader.load();
            PrimaryViewController primaryController = loader.getController();
            primaryController.setApp(this);


            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }


    public void openCrudMascota() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(App.class.getResource("crudMascota.fxml"));
            AnchorPane rootLayout = (AnchorPane) loader.load();
            MascotaViewController mascotaViewController = loader.getController();
            mascotaViewController.setApp(this);


            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }


    //servicios
    public void inicializarData(){
        Mascota mascota = new Mascota("12233", "juan", "perez");
        veterinaria.agregarMascota(mascota);
    }
}
