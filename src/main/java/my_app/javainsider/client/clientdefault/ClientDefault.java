package my_app.javainsider.client.clientdefault;

import my_app.javainsider.client.ClientImpl;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public abstract class ClientDefault {

    private long clientId = staticClientId;
    protected static long staticClientId = 10000;
    private String clientFirstName;
    private String clientMidleName;
    private String clientLastName;
    private String clientID;
    private String clientCpf;
    private String streetAdress;
    private String cepStreet;
    private long numberHouse;
    private String neighborhood;
    private String city;
    private String state;
    private String clientCellPhone;
    private LocalDate createdAt;
    private Locale localeBr = Locale.forLanguageTag("pt-BR");

    protected ClientDefault(long clientId, String clientFirstName, String clientMidleName, String clientLastName, String clientID, String clientCpf, String streetAdress, String cepStreet, long numberHouse, String neighborhood, String city, String state, String clientCellPhone, LocalDate createdAt) {
        this.clientId = clientId;
        this.clientFirstName = clientFirstName;
        this.clientMidleName = clientMidleName;
        this.clientLastName = clientLastName;
        this.clientID = clientID;
        this.clientCpf = clientCpf;
        this.streetAdress = streetAdress;
        this.cepStreet = cepStreet;
        this.numberHouse = numberHouse;
        this.neighborhood = neighborhood;
        this.city = city;
        this.state = state;
        this.clientCellPhone = clientCellPhone;
        this.createdAt = createdAt;
    }

    protected ClientDefault(){}

    protected long getClientId() {
        return clientId;
    }

    protected void setClientId(long clientId) {
        this.clientId = clientId;
    }

    protected String getClientFirstName() {
        return clientFirstName;
    }

    protected void setClientFirstName(String clientFirstName) {
        this.clientFirstName = clientFirstName;
    }

    protected String getClientMidleName() {
        return clientMidleName;
    }

    protected void setClientMidleName(String clientMidleName) {
        this.clientMidleName = clientMidleName;
    }

    protected String getClientLastName() {
        return clientLastName;
    }

    protected void setClientLastName(String clientLastName) {
        this.clientLastName = clientLastName;
    }

    protected String getClientID() {
        return clientID;
    }

    protected void setClientID(String clientID) {
        this.clientID = clientID;
    }

    protected String getClientCpf() {
        return clientCpf;
    }

    protected void setClientCpf(String clientCpf) {
        this.clientCpf = clientCpf;
    }

    protected String getStreetAdress() {
        return streetAdress;
    }

    protected void setStreetAdress(String streetAdress) {
        this.streetAdress = streetAdress;
    }

    protected String getCepStreet() {
        return cepStreet;
    }

    protected String setCepStreet(String cepStreet) {
        this.cepStreet = cepStreet;
        return this.getCepStreet();
    }

    protected long getNumberHouse() {
        return numberHouse;
    }

    protected long setNumberHouse(long numberHouse) {

        this.numberHouse = numberHouse;
        return this.getNumberHouse();
    }

    protected String getNeighborhood() {
        return neighborhood;
    }

   protected String setNeighborhood(String neighborhood) {

        this.neighborhood = neighborhood;
        return this.getNeighborhood();
    }

   protected String getCity() {
        return city;
    }

    protected String setCity(String city) {
        this.city = city;
        return this.getCity();
    }

    protected String getState() {
        return state;
    }

    protected String setState(String state) {
        this.state = state;
        return this.getState();
    }

    protected String getClientCellPhone() {
        return clientCellPhone;
    }

    protected String setClientCellPhone(String clientCellPhone) {
        this.clientCellPhone = clientCellPhone;
        return this.getClientCellPhone();
    }



   protected LocalDate getCreatedAt() {
        return createdAt;
    }

    protected void setCreatedAt(LocalDate createdAt) {
        createdAt = createdAt;
    }

    protected abstract void createClient(String clientFistName, String clientMidleName, String clientLastName, String clientID, String clientCpf, String streetAdress, String cepStreet, long numberHouse, String neighborhood, String city, String state, String clientCellPhone);
    protected abstract ClientImpl findClientByCpf(String clientCpf);
    protected abstract ClientImpl findClientByID(String clientID);
    protected abstract void setClientCpf(String clientID, String newClientCpf);
    protected abstract void setClientID(String clientCpf, String newClientID);
    protected abstract void setClientFirstname(String clientCpf, String newClientFirstName);
    protected abstract void setClientMidleName(String clientCpf, String newClientMidleName);
    protected abstract void setClientLastName(String clientCpf, String newClientLastName);
    protected abstract void setClientAdress(String clientCpf, String newAdress);
    protected abstract void setClientCellPhone(String clientCpf, String newCellPhone);
    protected abstract void setStreetAdress(String clientCpf, String newStreetCpf);
    protected abstract void setCepStreet(String clientCpf, String newCepStreet);
    protected abstract void setNumberHouse(String clientCpf, long newNumberHouse);
    protected abstract void setNeighborhood(String clientCpf, String newNeighborhood);
    protected abstract void setCity(String clientCpf, String newCity);
    protected abstract void setState(String clientCpf, String newState);
    protected abstract void deleteClient(String clientCpf);
    protected abstract void printClients();

    private static String safe(String value) {
        return value == null ? "" : value.trim();
    }

    @Override
    public String toString() {
//        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL);
//        String createdAtToString = createdAt.format(dateTimeFormatter).toString();
//        return String.format(localeBr, "Id: %d | Nome: %s %s %-55s | ID.: %s | CPF: %s | Endereço: %-75s | CEP: %s | Casa Nº: %d | Bairro: %-35s | Cidade: %-35s | Estado: %s | Tell. Contato: %s | Data Cadastro: %s ", clientId, clientFirstName, clientMidleName, clientLastName, clientID, clientCpf, streetAdress, cepStreet, numberHouse, neighborhood, city, state, clientCellPhone, createdAtToString);
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL)
                .withLocale(localeBr);
        String createdAtToString = createdAt.format(dateTimeFormatter);

        return String.format(
                localeBr,
                "Id: %-6d | Nome: %-20s | Nome do meio: %-20s | Último nome: %-24s | ID.: %-16s | CPF: %-16s | Endereço: %-35s | CEP: %-12s | Casa Nº: %-8d | Bairro: %-24s | Cidade: %-24s | Estado: %-4s | Tell. Contato: %-18s | Data Cadastro: %s",
                clientId,
                safe(clientFirstName),
                safe(clientMidleName),
                safe(clientLastName),
                safe(clientID),
                safe(clientCpf),
                safe(streetAdress),
                safe(cepStreet),
                numberHouse,
                safe(neighborhood),
                safe(city),
                safe(state),
                safe(clientCellPhone),
                createdAtToString
        );
    }
}
