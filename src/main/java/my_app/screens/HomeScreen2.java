package my_app.screens;

import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.kordamp.ikonli.javafx.FontIcon;


public class HomeScreen2 extends VBox {

    FontIcon menuIconUser = new FontIcon("fas-user-injured");
    Menu menuClient = new Menu("Paciente", menuIconUser);

    FontIcon menuAddIconUsers = new FontIcon("fas-keyboard");
    MenuItem menuCreateClient = new MenuItem("Cadastrar", menuAddIconUsers);

    FontIcon menuFindClientIkon = new FontIcon("fas-search");
    Menu menuFindClient = new Menu("Buscar", menuFindClientIkon);

    Menu menuFindClientByCpf = new Menu("CPF");
    Menu menuFindClientById = new Menu("Identidade");

    FontIcon menuSetClientIkon = new FontIcon("fas-user-edit");
    Menu menuSetClient = new Menu("Alterar", menuSetClientIkon);

    Menu menuSetClientCpf = new Menu("CPF");
    Menu menuSetClientId = new Menu("Identidade");
    Menu menuSetClientFirstName = new Menu("Nome");
    Menu menuSetClientMidleName = new Menu("Nome do meio");
    Menu menuSetClientLastName = new Menu("Último nome");
    Menu menuSetClientAdress = new Menu("Nome da rua");
    Menu menuSetClientCelPhone = new Menu("Telefone");
    Menu menuSetClientCepStreet = new Menu("CEP");
    Menu menuSetClientNumberHouse = new Menu("Nº da casa");
    Menu menuSetClientNeighborhood = new Menu("Bairro");
    Menu menuSetClientCity = new Menu("Cidade");
    Menu menuSetClientState = new Menu("Estado");

    FontIcon menuShowClientsIkon = new FontIcon("mdi2v-view-list");
    Menu menuShowClients = new Menu("Listar", menuShowClientsIkon);


    FontIcon menuDeleteClientIkon = new FontIcon("fas-trash-alt");
    Menu menuDeletClient = new Menu("Deletar", menuDeleteClientIkon);


    FontIcon menuPisicologistyIkon = new FontIcon("mdi2b-brain");
    Menu menuPisicologisty = new Menu("Pisicólogo", menuPisicologistyIkon);

    FontIcon menuCalendarPlus = new FontIcon("far-calendar-plus");
    Menu menuAppoiment = new Menu("Agendamentos", menuCalendarPlus);


    FontIcon menuCoinsIkon = new FontIcon("fas-coins");
    Menu menuCashRegister = new Menu("Financeiro", menuCoinsIkon);

    FontIcon menuCashPlusIkon = new FontIcon("mdi2c-cash-plus");
    Menu accountsReceivable = new Menu("Recebimentos", menuCashPlusIkon);

    FontIcon menuLandMark = new FontIcon("fas-landmark");
    Menu tax = new Menu("Imposto de renda", menuLandMark);

    FontIcon menuExitIkon = new FontIcon("mdi2c-close-box-outline");
    Menu menuExit = new Menu("Fechar", menuExitIkon);

    MenuBar menuBar = new MenuBar(menuClient, menuPisicologisty, menuAppoiment, menuCashRegister, menuExit);

    private final VBox contentArea = new VBox();

    {

        menuBarAndAllMenus();
        getChildren().add(contentArea);
        setStyles();
        contentArea.setSpacing(20);
    }

    private void setStyles() {
        menuSetClient.setStyle("""
                -fx-font-weight: bold;
                """);

        menuFindClient.setStyle("""
                -fx-font-weight: bold;
                """);
    }

    private void menuBarAndAllMenus() {
        getChildren().add(menuBar);
        menuClient.getItems().addAll(
                menuCreateClient,
                menuFindClient,
                menuSetClient,
                menuShowClients,
                menuDeletClient

        );

        menuCreateClient.setAccelerator(
                new KeyCodeCombination(KeyCode.C, KeyCombination.CONTROL_DOWN)
        );

        menuSetClient.getItems().addAll(
                menuSetClientCpf,
                menuSetClientId,
                menuSetClientFirstName,
                menuSetClientMidleName,
                menuSetClientLastName,
                menuSetClientAdress,
                menuSetClientCelPhone,
                menuSetClientCepStreet,
                menuSetClientNumberHouse,
                menuSetClientNeighborhood,
                menuSetClientCity,
                menuSetClientState

        );

        menuFindClient.getItems().addAll(
                menuFindClientByCpf,
                menuFindClientById
        );

        menuCashRegister.getItems().addAll(
                accountsReceivable,
                tax
        );

        menuCreateClient.setOnAction(ev -> openCreateClientScreen());
    }

    public void openCreateClientScreen() {
        ScreenCreateClient createClientScreen = new ScreenCreateClient();
        contentArea.getChildren().setAll(createClientScreen);
    }
}
