package Prueba;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PedidoPbTest {

        @Test
        void testCodigoPedidoValido() {
            PedidoPb pedido = new PedidoPb("P123", "Carlos", 10, 50.0, LocalDate.now());
            assertEquals("El pedido ha sido registrado correctamente", pedido.registrar());
        }

        @Test
        void testCodigoPedidoInvalido() {
            PedidoPb pedido = new PedidoPb("X999", "Carlos", 10, 50.0, LocalDate.now());
            assertEquals("Ingrese un código de pedido válido", pedido.registrar());
        }

        @Test
        void testNombreClienteInvalido() {
            PedidoPb pedido = new PedidoPb("P123", "A1", 10, 50.0, LocalDate.now());
            assertEquals("El nombre del cliente debe tener al menos tres caracteres alfabéticos", pedido.registrar());
        }

        @Test
        void testNumeroMesaInvalido() {
            PedidoPb pedido = new PedidoPb("P123", "Carlos", 60, 50.0, LocalDate.now());
            assertEquals("Ingrese un número de mesa válido", pedido.registrar());
        }

        @Test
        void testMontoTotalInvalido() {
            PedidoPb pedido = new PedidoPb("P123", "Carlos", 10, 0.0, LocalDate.now());
            assertEquals("El monto total debe ser mayor a cero", pedido.registrar());
        }

        @Test
        void testFechaPedidoInvalida() {
            PedidoPb pedido = new PedidoPb("P123", "Carlos", 10, 50.0, LocalDate.now().minusDays(1));
            assertEquals("La fecha del pedido debe ser la fecha actual", pedido.registrar());
        }
    }
