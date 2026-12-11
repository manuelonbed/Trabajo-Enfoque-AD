import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Contrato {

    private final String nif;
    private final String adjudicatario;
    private final String objetoGenerico;
    private final String objeto;
    private final LocalDateTime fechaAdjudicacion;
    private final BigDecimal importe;
    private final String proveedoresConsultados;
    private final String tipoContrato;

    public Contrato(String nif, String adjudicatario, String objetoGenerico, String objeto,
                    LocalDateTime fechaAdjudicacion, BigDecimal importe, String proveedoresConsultados, String tipoContrato) {
        this.nif = nif;
        this.adjudicatario = adjudicatario;
        this.objetoGenerico = objetoGenerico;
        this.objeto = objeto;
        this.fechaAdjudicacion = fechaAdjudicacion;
        this.importe = importe;
        this.proveedoresConsultados = proveedoresConsultados;
        this.tipoContrato = tipoContrato;
    }

    public String getNif() {
        return nif;
    }

    public String getAdjudicatario() {
        return adjudicatario;
    }

    public String getObjetoGenerico() {
        return objetoGenerico;
    }

    public String getObjeto() {
        return objeto;
    }

    public LocalDateTime getFechaAdjudicacion() {
        return fechaAdjudicacion;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public String getProveedoresConsultados() {
        return proveedoresConsultados;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    @Override
    public String toString() {
        return "Contrato{" +
                "nif='" + nif + '\'' +
                ", adjudicatario='" + adjudicatario + '\'' +
                ", objetoGenerico='" + objetoGenerico + '\'' +
                ", objeto='" + objeto + '\'' +
                ", fechaAdjudicacion=" + fechaAdjudicacion +
                ", importe=" + importe +
                ", proveedoresConsultados='" + proveedoresConsultados + '\'' +
                ", tipoContrato='" + tipoContrato + '\'' +
                '}';
    }
}
