package my_app.screens;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import my_app.javainsider.client.ClientOrderControler;
import org.kordamp.ikonli.javafx.FontIcon;

public class ScreenCreateClient extends HBox {

    //Test

    private final ClientOrderControler clientOrderControler;

        Text addClient = new Text("CADASTRO DE PACIENTES");

        Text textNameDescription = new Text("NOME COMPLETO");

        Text textName = new Text("Nome:");
        TextField areaOfName = new TextField("Digite o nome...");

        Text textMidleName = new Text("Nome do meio:");
        TextField areaOfMidleName = new TextField("Digite o nome do meio...");

        Text textLastName = new Text("Último nome:");
        TextField areaOfLastName = new TextField("Digite o último nome...");

        Text textDocsDescription = new Text("DOCUMENTOS");

        Text id = new Text("Identidade N°:");
        TextField areaOfId = new TextField("00.000.000-0");

        Text cpf = new Text("CPF Nº:");
        TextField areaOfCpf = new TextField("000.000.000-00");

        Text textLocaleDescription = new Text("ENDEREÇO");

        Text adress = new Text("Rua:");
        TextField areaOfAdress = new TextField("Digite o nome da rua...");

        Text cep = new Text("CEP:");
        TextField areaOfCep = new TextField("00.0000-000");

        Text numberOfHouse = new Text("Número da casa:");
        TextField areaOfNumberHouse = new TextField("0000");

        Text neighborhood = new Text("Bairro:");
        TextField areaOfNeighborhood = new TextField("Digite o bairro...");

        Text city = new Text("Cidade:");
        TextField areaOfCity = new TextField("Digite a cidade...");

        Text state = new Text("Estado:");
        TextField areaOfState = new TextField("Digite o estado");

        Text cell = new Text("N° do celular:");
        TextField areaOfCell = new TextField("(00)90000-0000");

        Button addPacientButton = new Button("Cadastrar");
        Button clearAllButton = new Button("Limpar");

    FontIcon menuIconUser = new FontIcon("fas-user-injured");
    Text descriptionAddClients = new Text("Preencha os dados do paciente,\nem seguida aperte o botão\nCadastrar.\n\nPara limpar os campos\n aperte o botão Limpar.");

        VBox addClients = new VBox(menuIconUser ,addClient, descriptionAddClients);
        VBox fullName = new VBox(textNameDescription, textName, areaOfName, textMidleName, areaOfMidleName, textLastName, areaOfLastName);
        VBox docs = new VBox(textDocsDescription, id, areaOfId, cpf, areaOfCpf);
        VBox adressBox = new VBox(textLocaleDescription, adress, areaOfAdress, cep, areaOfCep, numberOfHouse, areaOfNumberHouse, neighborhood, areaOfNeighborhood, city, areaOfCity, state, areaOfState, cell, areaOfCell);
        VBox buttonsPacients = new VBox(addPacientButton, clearAllButton);

        public ScreenCreateClient() {
            this(new ClientOrderControler());
        }

   public ScreenCreateClient(ClientOrderControler clientOrderControler) {
       this.clientOrderControler = clientOrderControler;
        getChildren().addAll(addClients ,fullName, docs, adressBox, buttonsPacients);
        setup();
        configureActions();
        setSpacing(20);
        setAlignment(Pos.TOP_LEFT);
        setPadding(new Insets(16));
        setStyle("""
        -fx-border-color: black;
        -fx-border-width: 1px;
        -fx-border-radius: 4px;
        -fx-padding: 10px;
        -fx-background-color: yellow;
        """);
        style();
    }

    private void configureActions() {
        clearAllButton.setOnAction(ev -> buttonClearAll());

        addPacientButton.setOnAction(ev -> {
            long numberOfHouse = 0L;
            String textNumber = areaOfNumberHouse.getText().trim();
            if (!textNumber.isEmpty()) {
                try {
                    numberOfHouse = Long.parseLong(textNumber);
                } catch (NumberFormatException ex) {
                    System.out.println("Número da casa inválido: " + textNumber);
                    return;
                }
            }

            this.clientOrderControler.orderControllerCreateClient(
                    areaOfName.getText(),
                    areaOfMidleName.getText(),
                    areaOfLastName.getText(),
                    areaOfId.getText(),
                    areaOfCpf.getText(),
                    areaOfAdress.getText(),
                    areaOfCep.getText(),
                    numberOfHouse,
                    areaOfNeighborhood.getText(),
                    areaOfCity.getText(),
                    areaOfState.getText(),
                    areaOfCell.getText()
            );
        });
    }

    private void setup() {
        addClient.setTextAlignment(TextAlignment.LEFT);
        areaOfName.setMaxSize(300, 0);
        areaOfMidleName.setMaxSize(300, 20);
        areaOfLastName.setMaxSize(300, 20);
        areaOfId.setMaxSize(300, 20);
        areaOfCpf.setMaxSize(300, 20);
        addClient.setTextAlignment(TextAlignment.CENTER);
        textName.setTextAlignment(TextAlignment.CENTER);
        areaOfAdress.setMaxSize(300, 20);
        areaOfCep.setMaxSize(300, 20);
        areaOfNumberHouse.setMaxSize(100, 20);
        areaOfNeighborhood.setMaxSize(300, 20);
        areaOfCity.setMaxSize(300, 20);
        areaOfState.setMaxSize(300, 20);
        areaOfCell.setMaxSize(200, 20);

        fullName.setAlignment(Pos.TOP_LEFT);
        fullName.setSpacing(20);
        fullName.setMaxSize(300, 200);
        docs.setAlignment(Pos.TOP_LEFT);
        docs.setSpacing(20);
        docs.setMaxSize(300, 200);
        adressBox.setSpacing(18);
        addClients.setSpacing(5);
        addClients.setMaxSize(20, 20);
        addClients.setAlignment(Pos.TOP_LEFT);

       menuIconUser.setIconSize(25);

       buttonsPacients.setSpacing(20);
    }

    private void style() {
        fullName.setStyle("""
        -fx-border-color: black;
        -fx-border-width: 1px;
        -fx-border-radius: 4px;
        -fx-padding: 10px;
        -fx-background-color: green;
        """);

        docs.setStyle("""
        -fx-border-color: black;
        -fx-border-width: 1px;
        -fx-border-radius: 4px;
        -fx-padding: 10px;
        -fx-background-color: blue;
        """);

        adressBox.setStyle("""
        -fx-border-color: black;
        -fx-border-width: 1px;
        -fx-border-radius: 4px;
        -fx-padding: 10px;
        -fx-background-color: red;
        """);

        addClients.setStyle("""
        -fx-border-color: black;
        -fx-border-width: 1px;
        -fx-border-radius: 4px;
        -fx-padding: 10px;
        -fx-background-color: white;
        """);

        addPacientButton.setStyle("""
                -fx-background-color: green; -fx-text-fill: white;
                """);
        addPacientButton.setFont(Font.font("System", FontWeight.BOLD, 15));

        clearAllButton.setStyle("""
                -fx-background-color: red; -fx-text-fill: white;
                """);
        clearAllButton.setFont(Font.font("System", FontWeight.BOLD, 15));
        textNameDescription.setFill(Color.WHITE);
        textNameDescription.setFont(Font.font("System", FontWeight.BOLD, 20));
        textName.setFill(Color.WHITE);
        textName.setFont(Font.font("System", FontWeight.BOLD, 15));
        textMidleName.setFill(Color.WHITE);
        textMidleName.setFont(Font.font("System", FontWeight.BOLD, 15));
        textLastName.setFill(Color.WHITE);
        textLastName.setFont(Font.font("System", FontWeight.BOLD, 15));

        textDocsDescription.setFill(Color.WHITE);
        textDocsDescription.setFont(Font.font("System", FontWeight.BOLD, 20));
        id.setFill(Color.WHITE);
        id.setFont(Font.font("System", FontWeight.BOLD, 15));
        cpf.setFill(Color.WHITE);
        cpf.setFont(Font.font("System", FontWeight.BOLD, 15));

        textLocaleDescription.setFill(Color.WHITE);
        textLocaleDescription.setFont(Font.font("System", FontWeight.BOLD, 20));
        adress.setFill(Color.WHITE);
        adress.setFont(Font.font("System", FontWeight.BOLD, 15));
        cep.setFill(Color.WHITE);
        cep.setFont(Font.font("System", FontWeight.BOLD, 15));
        numberOfHouse.setFill(Color.WHITE);
        numberOfHouse.setFont(Font.font("System", FontWeight.BOLD, 15));
        neighborhood.setFill(Color.WHITE);
        neighborhood.setFont(Font.font("System", FontWeight.BOLD, 15));
        city.setFill(Color.WHITE);
        city.setFont(Font.font("System", FontWeight.BOLD, 15));
        state.setFill(Color.WHITE);
        state.setFont(Font.font("System", FontWeight.BOLD, 15));
        cell.setFill(Color.WHITE);
        cell.setFont(Font.font("System", FontWeight.BOLD, 15));

        textName.setTextAlignment(TextAlignment.CENTER);

//        areaOfName.setStyle("-fx-text-alignment: center;");
//        areaOfName.applyCss();

    }

    private void buttonClearAll() {
        areaOfName.clear();
        areaOfMidleName.clear();
        areaOfLastName.clear();
        areaOfId.clear();
        areaOfCpf.clear();
        areaOfAdress.clear();
        areaOfCep.clear();
        areaOfNumberHouse.clear();
        areaOfNeighborhood.clear();
        areaOfCity.clear();
        areaOfState.clear();
        areaOfCell.clear();
    }

}


