import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.ResourceLock;
import org.junit.jupiter.api.parallel.Resources;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ResourceLock(Resources.SYSTEM_OUT)
class DemostracionBancoAndinoTest {
    @Test
    void elProgramaRegistraLaTransferenciaYEmiteLosExtractosConAdaptadoresSimulados() {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream consolaOriginal = System.out;
        try (PrintStream consolaDePrueba = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(consolaDePrueba);
            Main.main(new String[0]);
        } finally {
            System.setOut(consolaOriginal);
        }

        String salida = buffer.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("[POSTGRES] INSERT INTO transacciones"));
        assertTrue(salida.contains("[SMS] Para "));
        assertTrue(salida.contains("[PUSH] Para "));
        assertTrue(salida.contains("[ANTIFRAUDE] Enviando transacción"));
        assertTrue(salida.contains("Cuota de manejo cobrada a 001-1"));
        assertTrue(salida.contains("Cuota de manejo cobrada a 001-2"));
        assertTrue(salida.contains("Tarjeta - deuda: $0.0"));
        assertTrue(salida.contains("Crédito vivienda - pendiente:"));
    }
}
