package Main.Java.Contratos;

public class Contrato {
    // Atributos del contrato
    private String nif;
    private String adjudicatario;
    private String objetoGenerico;
    private String objeto;
    private String fechaAdjudicacion;
    private double importe;

    // Constructor
    public Contrato(String nif, String adjudicatario, String objetoGenerico, String objeto, double importe, String fechaAdjudicacion) {
        this.nif = nif;
        this.adjudicatario = adjudicatario;
        this.objetoGenerico = objetoGenerico;
        this.objeto = objeto;
        this.importe = importe;
        this.fechaAdjudicacion = fechaAdjudicacion;
    }

    // Getters
    public String getNif() { return nif; }
    public String getAdjudicatario() { return adjudicatario; }
    public String getObjetoGenerico() { return objetoGenerico; }
    public String getObjeto() { return objeto; }
    public double getImporte() { return importe; }
    public String getFechaAdjudicacion() { return fechaAdjudicacion; }
}
