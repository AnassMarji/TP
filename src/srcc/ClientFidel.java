package srcc;

public class ClientFidel extends Client {
    private String CodeFidelite;
    private float TauxReduction;

    public ClientFidel(String codeClient, String nomClient, String adrClient, String telClient, String codeFidelite, float tauxReduction) {
        super(codeClient, nomClient, adrClient, telClient);
        this.CodeFidelite = codeFidelite;
        this.TauxReduction = tauxReduction;
    }

    public String getCodeFidelite() {
        return CodeFidelite;
    }

    public float getTauxReduction() {
        return TauxReduction;
    }

    @Override
    public String toString() {
        return "ClientFidel [CodeFidelite=" + CodeFidelite + ", TauxReduction=" + TauxReduction + ", " + super.toString() + "]";
    }
}
