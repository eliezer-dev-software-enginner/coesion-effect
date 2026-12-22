package my_app.screens;

import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import my_app.javainsider.client.ClientImpl;
import my_app.javainsider.client.ClientOrderControler;
import org.kordamp.ikonli.javafx.FontIcon;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ScreenClientList extends VBox {

    private final ClientOrderControler clientOrderControler;

    FontIcon menuShowClientsIkon = new FontIcon("mdi2v-view-list");

    Text descriptionOfTheListClient = new Text("PACIENTES CADASTRADOS");

    TableView<ClientImpl> clientListTable = new TableView<>();

//    TextArea clientListOutput = new TextArea();

    Button listed = new Button("LISTAR");

//    VBox screenClientsList = new VBox(descriptionOfTheListClient, clientListOutput, listed);

    public ScreenClientList(ClientOrderControler clientOrderControler){
        this.clientOrderControler = clientOrderControler;
        setupColumns();
        getChildren().addAll(menuShowClientsIkon ,descriptionOfTheListClient, clientListTable, listed);
        setup();
    }

    private void setupColumns() {
        TableColumn<ClientImpl, String> colId = new TableColumn<>("Id");
        colId.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getClientId())));
        configureColumn(colId, 80);

        TableColumn<ClientImpl, String> colName = new TableColumn<>("Nome");
        colName.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getClientFirstName()));
        configureColumn(colName, 130);

        TableColumn<ClientImpl, String> colMidleName = new TableColumn<>("Nome do meio");
        colMidleName.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getClientMidleName()));
        configureColumn(colMidleName, 160);

        TableColumn<ClientImpl, String> colLastName = new TableColumn<>("Último nome");
        colLastName.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getClientLastName()));
        configureColumn(colLastName, 150);

        TableColumn<ClientImpl, String> colID = new TableColumn<>("Identidade");
        colID.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getClientID()));
        configureColumn(colID, 130);

        TableColumn<ClientImpl, String> colCpf = new TableColumn<>("CPF");
        colCpf.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getClientCpf()));
        configureColumn(colCpf, 150);

        TableColumn<ClientImpl, String> colAdress = new TableColumn<>("Rua");
        colAdress.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStreetAdress()));
        configureColumn(colAdress, 190);

        TableColumn<ClientImpl, String> colCep = new TableColumn<>("CEP");
        colCep.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCepStreet()));
        configureColumn(colCep, 115);

        TableColumn<ClientImpl, String> colNumberHouse = new TableColumn<>("Casa Nº");
        colNumberHouse.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getNumberHouse())));
        configureColumn(colNumberHouse, 100);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
          "d 'de' MMM 'de' yyyy", Locale.of("pt", "BR")
        );
        TableColumn<ClientImpl, String> colCreatedAt = new TableColumn<>("Data do cadastro");
        colCreatedAt.setCellValueFactory(c -> {
            var data = c.getValue().getCreatedAt();
            return new SimpleStringProperty(data != null ? data.format(formatter) : "");
        });
        configureColumn(colCreatedAt, 160);

        clientListTable.getColumns().setAll(
          colId, colName, colMidleName, colLastName,
          colID, colCpf, colAdress, colCep, colNumberHouse, colCreatedAt
        );
    }

    private void configureColumn(TableColumn<ClientImpl, String> column, double width) {
        column.setMinWidth(width);
        column.setPrefWidth(width);
        column.setStyle("-fx-alignment: CENTER;");
        column.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(item);
                    setGraphic(null);
                    setAlignment(Pos.CENTER);
                }
//                setAlignment(Pos.CENTER);
//                setText(empty || item == null ? null : item);
            }
        });
    }

    private void setup() {
        setAlignment(Pos.CENTER);
        setSpacing(20);
        setPadding(new Insets(20));
        setMaxWidth(Double.MAX_VALUE);
        setMaxHeight(Double.MAX_VALUE);

        clientListTable.setEditable(false);
//        clientListTable.setWrapText(false);
        clientListTable.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);

        clientListTable.setMaxWidth(Double.MAX_VALUE);
        clientListTable.setMaxHeight(Double.MAX_VALUE);
        clientListTable.setPrefHeight(600);
        VBox.setVgrow(clientListTable, Priority.ALWAYS);

//        Label emptyPlaceholder = new Label("Nenhum cliente cadastrado.");
//        emptyPlaceholder.setStyle("-fx-text-fill: #555555; -fx-font-size: 14px;");
//        clientListTable.setPlaceholder(emptyPlaceholder);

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
        listed.setOnAction(ev -> {
            clientListTable.getItems().setAll(clientOrderControler.getClientsForTable());
            clientListTable.refresh();
        });
    }

//    private void configureActions() {
//        listed.setOnAction(ev -> {
//            clientListTable.getItems().setAll(ClientImpl.getClientsList());
//            clientListTable.refresh();
//        });
//    }
}
