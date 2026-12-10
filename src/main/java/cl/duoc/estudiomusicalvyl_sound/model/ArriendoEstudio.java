package cl.duoc.estudiomusicalvyl_sound.model;


//No se instancia directamente; define los atributos y comportamientos
// comunes a todo arriendo de estudio, obligando a que las clases hijas concreten lo que varíax
public abstract class ArriendoEstudio implements Cotizable {
    private String codigo;
    private int horas;
    private String equipamientoBase;
    private String estado;
    private Cliente cliente;

    public ArriendoEstudio() {
    }

    public ArriendoEstudio(String codigo, int horas, String equipamientoBase, String estado, Cliente cliente) {
        this.codigo = codigo;
        this.horas = horas;
        this.equipamientoBase = equipamientoBase;
        this.estado = estado;
        this.cliente = cliente;
    }

    // Genera aquí con Generate -> Getter and Setter los 5 atributos

    protected double calcularRecargoEquipamiento() {
        if ("PRO".equalsIgnoreCase(equipamientoBase)) {
            return 10000.0;
        }
        return 0.0;
    }

    @Override
    public double calcularCostoTotal(double porcentajeDescuento) {
        double total = calcularCostoTotal();
        return total - (total * (porcentajeDescuento / 100.0));
    }

    public abstract String getTipoArriendo();

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getEquipamientoBase() {
        return equipamientoBase;
    }

    public void setEquipamientoBase(String equipamientoBase) {
        this.equipamientoBase = equipamientoBase;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }
}