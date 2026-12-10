package cl.duoc.estudiomusicalvyl_sound.model;

public class ArriendoConProductor extends ArriendoEstudio {
    private String especialidadProductor;
    private boolean incluyeMezclaMaster;

    public ArriendoConProductor() {
    }

    public ArriendoConProductor(String codigo, int horas, String equipamientoBase, String estado, Cliente cliente,
                                String especialidadProductor, boolean incluyeMezclaMaster) {
        super(codigo, horas, equipamientoBase, estado, cliente);
        this.especialidadProductor = especialidadProductor;
        this.incluyeMezclaMaster = incluyeMezclaMaster;
    }

    // Genera aquí con Generate -> Getter and Setter para especialidadProductor e incluyeMezclaMaster

    @Override
    public double calcularCostoTotal() {
        double total = (25000.0 * getHoras()) + calcularRecargoEquipamiento();
        if (incluyeMezclaMaster) {
            total += 20000.0;
        }
        return total;
    }

    public String getEspecialidadProductor() {
        return especialidadProductor;
    }

    public void setEspecialidadProductor(String especialidadProductor) {
        this.especialidadProductor = especialidadProductor;
    }

    public boolean isIncluyeMezclaMaster() {
        return incluyeMezclaMaster;
    }

    public void setIncluyeMezclaMaster(boolean incluyeMezclaMaster) {
        this.incluyeMezclaMaster = incluyeMezclaMaster;
    }

    @Override
    public String getTipoArriendo() {
        return "CON_PRODUCTOR";

    }
}