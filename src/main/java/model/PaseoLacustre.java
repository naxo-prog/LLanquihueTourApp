package model;

public class PaseoLacustre extends ServicioTuristico{

    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre,
                         int duracionHoras,
                         String tipoEmbarcacion) {

        super(nombre, duracionHoras);

        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public String mostrarInformacion() {
        return super.toString() +
                ", tipoEmbarcacion='" + tipoEmbarcacion + "'";
    }

    @Override
    public String mostrarResumen() {

        return "Paseo Lacustre: "
                + getNombre()
                + " (" + getDuracionHoras()
                + " horas)";

    }

}
