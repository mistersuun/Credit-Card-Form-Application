package com.etslab.creditcardformapplication;

import com.etslab.creditcardformapplication.Implementation.FormMediator;
import com.etslab.creditcardformapplication.Implementation.FormView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        FormMediator mediator = new FormMediator();

        FormView formView = new FormView(mediator);

        Scene scene = new Scene(formView, 600, 500);

        primaryStage.setTitle("Formulaire de Paiement");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
