package Prueba;

import java.time.LocalDate;

/**
 * Clase PedidoPb
 * Representa un pedido en el restaurante y valida sus datos.
 * Fase Azul: Refactorización y documentación básica.
 */
public class PedidoPb {
    private String codigo;
    private String cliente;
    private int mesa;
    private double monto;
    private LocalDate fecha;

    /**
     * Constructor con parámetros para inicializar un pedido.
     */
    public PedidoPb(String codigo, String cliente, int mesa, double monto, LocalDate fecha) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.mesa = mesa;
        this.monto = monto;
        this.fecha = fecha;
    }

    /**
     * Metodo registrar:
     * Valida los datos del pedido y devuelve un mensaje según el resultado.
     */
    public String registrar() {
        // Validación de campos obligatorios
        if (codigo == null || cliente == null || fecha == null) {
            return "Debe ingresar todos los datos requeridos";
        }

        // Validación de código
        if (!codigo.matches("P\\d{3}")) {
            return "Ingrese un código de pedido válido";
        }

        // Validación de cliente
        if (!cliente.matches("[a-zA-Z]{3,}")) {
            return "El nombre del cliente debe tener al menos tres caracteres alfabéticos";
        }

        // Validación de mesa
        if (mesa < 1 || mesa > 50) {
            return "Ingrese un número de mesa válido";
        }

        // Validación de monto
        if (monto <= 0) {
            return "El monto total debe ser mayor a cero";
        }

        // Validación de fecha
        if (!fecha.equals(LocalDate.now())) {
            return "La fecha del pedido debe ser la fecha actual";
        }

        // Si todo es correcto
        return "El pedido ha sido registrado correctamente";
    }
}