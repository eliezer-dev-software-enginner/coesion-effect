package my_app.javainsider.Pisicologisty.PisicologistyDeafult;

public abstract class PisicologistyDefault {

    private long pisicologistyId;
    private static long pisicologistyStaticId;
    private String pscologistyCRP;
    private String pisicologistyCpf;
    private String pisicologistyFirstName;
    private String pisicologistyMidleName;
    private String pisicologistyLastName;
    private String pisicologistyStreetAdress;
    private long pisicologistyNumberHouse;
    private String pisicologistyCep;
    private String pisicologistyNeighBorhood;
    private String pisicologistyState;

    public PisicologistyDefault(long pisicologistyId, String pscologistyCRP, String pisicologistyCpf, String pisicologistyFirstName, String pisicologistyMidleName, String pisicologistyLastName, String pisicologistyStreetAdress, long pisicologistyNumberHouse, String pisicologistyCep, String pisicologistyNeighBorhood, String pisicologistyState) {
        this.pisicologistyId = pisicologistyId;
        this.pscologistyCRP = pscologistyCRP;
        this.pisicologistyCpf = pisicologistyCpf;
        this.pisicologistyFirstName = pisicologistyFirstName;
        this.pisicologistyMidleName = pisicologistyMidleName;
        this.pisicologistyLastName = pisicologistyLastName;
        this.pisicologistyStreetAdress = pisicologistyStreetAdress;
        this.pisicologistyNumberHouse = pisicologistyNumberHouse;
        this.pisicologistyCep = pisicologistyCep;
        this.pisicologistyNeighBorhood = pisicologistyNeighBorhood;
        this.pisicologistyState = pisicologistyState;
    }


    protected abstract void createPisicologisty(String pscologistyCRP, String pisicologistyCpf, String pisicologistyFirstName, String pisicologistyMidleName, String pisicologistyLastName, String pisicologistyStreetAdress, long pisicologistyNumberHouse, String pisicologistyCep, String pisicologistyNeighBorhood, String pisicologistyState);
    protected abstract void pisicologistyChangeCRP(String psicologistyCpf, String newPisicologistyCRP);
    protected abstract void pisicologistyChangeCpf(String pisicologistyCRP, String newPsicologistyCpf);
    protected abstract void pisicologistyChangeFirstName(String pisicologistyCpf, String newPsisicologistyFirstName);
    protected abstract void pisicologistyChangeMidleName(String pisicologistyCpf , String newPisicologistyMidleName);
    protected abstract void pisicologistyChangeLastName(String pisicologistyCpf, String newPisicologistyLastName);
    protected abstract void pisicologistyChangeStreetAdress(String pisicologistyCpf, String newPisicologistyStreetAdress);
    protected abstract void pisicologistyChangeNumberHouse(String pisicologistyCpf, String newPisicologistyNumberHouse);
    protected abstract void pisicologistyChangeCep(String pisicologistyCpf, String newPisicologistyCep);
    protected abstract void pisicologistyChangeNeighBorhood(String pisicologistyCpf, String newPisicologistyNeighBorhood);
    protected abstract void pisicologistyChange(String pisicologistyCpf, String newPisicologistyState);
}
