package cl.duoc.estudiomusicalvyl_sound.model;

public class ArriendoSinProductor extends ArriendoEstudio {
    private String nivelExperiencia;
    private boolean traeInstrumentos;

    public ArriendoSinProductor() {
    }

    public ArriendoSinProductor(String codigo, int horas, String equipamientoBase, String estado, Cliente cliente,
                                String nivelExperiencia, boolean traeInstrumentos) {
        super(codigo, horas, equipamientoBase, estado, cliente);
        this.nivelExperiencia = nivelExperiencia;
        this.traeInstrumentos = traeInstrumentos;
    }

    // Genera aquí con Generate -> Getter and Setter para nivelExperiencia y traeInstrumentos

    @Override
    public double calcularCostoTotal() {
        double tarifaHora = 15000.0;
        if (traeInstrumentos) {
            tarifaHora -= 3000.0;
        }
        return (tarifaHora * getHoras()) + calcularRecargoEquipamiento();
    }

    public String getNivelExperiencia() {
        return nivelExperiencia;
    }

    public void setNivelExperiencia(String nivelExperiencia) {
        this.nivelExperiencia = nivelExperiencia;
    }

    public boolean isTraeInstrumentos() {
        return traeInstrumentos;
    }

    public void setTraeInstrumentos(boolean traeInstrumentos) {
        this.traeInstrumentos = traeInstrumentos;
    }

    @Override
    public String getTipoArriendo() {
        return "SIN_PRODUCTOR";

    }
}
