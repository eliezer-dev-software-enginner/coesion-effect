package my_app.screens;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import org.kordamp.ikonli.javafx.FontIcon;

public class ScreenCreateClient extends HBox {

    //Test

        Text addClient = new Text("CADASTRO DE PACIENTES");

        Text textNameDescription = new Text("NOME COMPLETO");

        Text textName = new Text("Nome:");
        TextArea areaOfName = new TextArea("Digite o nome...");

        Text textMidleName = new Text("Nome do meio:");
        TextArea areaOfMidleName = new TextArea("Digite o nome do meio...");

        Text textLastName = new Text("Último nome:");
        TextArea areaOfLastName = new TextArea("Digite o último nome...");

        Text textDocsDescription = new Text("DOCUMENTOS");

        Text id = new Text("Identidade N°:");
        TextArea areaOfId = new TextArea("Digite o n° da identidade...");

        Text cpf = new Text("CPF Nº:");
        TextArea areaOfCpf = new TextArea("Digite o n° do CPF...");

        Text textLocaleDescription = new Text("LOCALIZAÇÃO");

        Text adress = new Text("Endereço");
        TextArea areaOfAdress = new TextArea("Digite o nome da rua...");

        Text cep = new Text("CEP:");
        TextArea areaOfCep = new TextArea("Digite o CEP...");

        Text numberOfHouse = new Text("Número da casa:");
        TextArea areaOfNumberHouse = new TextArea("Digite o número da casa...");

        Text neighborhood = new Text("Bairro:");
        TextArea areaOfNeighborhood = new TextArea("Digite o bairro...");

        Text city = new Text("Cidade:");
        TextArea areaOfCity = new TextArea("Digite a cidade...");

        Text state = new Text("Estado:");
        TextArea areaOfState = new TextArea("Digite o estado");

        Text cell = new Text("N° do celular:");
        TextArea areaOfCell = new TextArea("Digite o n° do cleluar...");

        Button addPacientButton = new Button("Cadastrar");

    FontIcon menuIconUser = new FontIcon("fas-user-injured");
    Text descriptionAddClients = new Text("Preencha os dados do paciente,\nem seguida aperte o botão\ncadastrar.");

        VBox addClients = new VBox(menuIconUser ,addClient, descriptionAddClients);
        VBox fullName = new VBox(textNameDescription, textName, areaOfName, textMidleName, areaOfMidleName, textLastName, areaOfLastName);
        VBox docs = new VBox(textDocsDescription, id, areaOfId, cpf, areaOfCpf);
        VBox adressBox = new VBox(textLocaleDescription, adress, areaOfAdress, cep, areaOfCep, numberOfHouse, areaOfNumberHouse, neighborhood, areaOfNeighborhood, city, areaOfCity, state, areaOfState, cell, areaOfCell);

    {
        getChildren().addAll(addClients ,fullName, docs, adressBox, addPacientButton);
        setup();

        setSpacing(20);
        setAlignment(Pos.CENTER);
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

    private void setup() {
        addClient.setTextAlignment(TextAlignment.LEFT);
        areaOfName.setMaxSize(300, 20);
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
        docs.setAlignment(Pos.TOP_LEFT);
        docs.setSpacing(20);
        adressBox.setSpacing(20);
        addClients.setSpacing(5);
       addClients.setPrefSize(20, 20);

       menuIconUser.setIconSize(25);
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
    }

}


