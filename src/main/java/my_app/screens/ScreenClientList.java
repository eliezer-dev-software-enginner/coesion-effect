package my_app.screens;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import my_app.javainsider.client.ClientOrderControler;
import org.kordamp.ikonli.javafx.FontIcon;

public class ScreenClientList extends VBox {

    private final ClientOrderControler clientOrderControler;

    FontIcon menuShowClientsIkon = new FontIcon("mdi2v-view-list");

    Text descriptionOfTheListClient = new Text("PACIENTES CADASTRADOS");

    TextArea clientListOutput = new TextArea();

    Button listed = new Button("LISTAR");

//    VBox screenClientsList = new VBox(descriptionOfTheListClient, clientListOutput, listed);

    public ScreenClientList(ClientOrderControler clientOrderControler){
        this.clientOrderControler = clientOrderControler;
        getChildren().addAll(menuShowClientsIkon ,descriptionOfTheListClient, clientListOutput, listed);
        setup();
    }

    private void setup() {
        setAlignment(Pos.CENTER);
        setSpacing(20);
        setPadding(new Insets(20));
        setMaxWidth(Double.MAX_VALUE);
        setMaxHeight(Double.MAX_VALUE);

        clientListOutput.setEditable(false);
        clientListOutput.setWrapText(false);

        clientListOutput.setMaxWidth(Double.MAX_VALUE);
        clientListOutput.setMaxHeight(Double.MAX_VALUE);
        clientListOutput.setPrefHeight(600);
        VBox.setVgrow(clientListOutput, Priority.ALWAYS);
        configureActions();

        setStyle("""
        -fx-border-color: black;
        -fx-border-width: 1px;
        -fx-border-radius: 4px;
        -fx-padding: 10px;
        -fx-background-color: red;
        """);

        setStyle();

        menuShowClientsIkon.setIconSize(40);
    }

    private void setStyle() {
        descriptionOfTheListClient.setStyle("""
        -fx-fill: white;
        -fx-font-weight: bold;
        -fx-font-size: 18px;
        """);

        listed.setStyle("""
                -fx-background-color: green; -fx-text-fill: white;
                """);

        menuShowClientsIkon.setStyle("-fx-icon-color: white;");
    }

    private void configureActions() {
        listed.setOnAction(ev ->
                clientListOutput.setText(clientOrderControler.orderControlerPrintClientAsText())
                );
    }
}
