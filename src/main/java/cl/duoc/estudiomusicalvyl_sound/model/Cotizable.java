package cl.duoc.estudiomusicalvyl_sound.model;

    public interface Cotizable {
        double calcularCostoTotal();
        double calcularCostoTotal(double porcentajeDescuento); // Sobrecarga para cumplir IE 1.2.1
    }

