import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraIRTest {

    @Test
    void deveRetornarIsencaoParaRendaAte5000() {
        double resultado = CalculadoraIR.calcularIR(5000.00);

        assertEquals(0.0, resultado, 0.01);
    }

    @Test
    void deveCalcularIRComDescontoDe75PorCento() {
        double resultado = CalculadoraIR.calcularIR(5200.00);
        double esperado = 5200.00 * 0.275 * 0.25;

        assertEquals(esperado, resultado, 0.01);
    }

    @Test
    void deveCalcularIRComDescontoDe50PorCento() {
        double resultado = CalculadoraIR.calcularIR(5750.00);
        double esperado = 5750.00 * 0.275 * 0.50;

        assertEquals(esperado, resultado, 0.01);
    }

    @Test
    void deveCalcularIRComDescontoDe25PorCento() {
        double resultado = CalculadoraIR.calcularIR(6250.00);
        double esperado = 6250.00 * 0.275 * 0.75;

        assertEquals(esperado, resultado, 0.01);
    }

    @Test
    void deveCalcularIRComDescontoDe10PorCento() {
        double resultado = CalculadoraIR.calcularIR(7000.00);
        double esperado = 7000.00 * 0.275 * 0.90;

        assertEquals(esperado, resultado, 0.01);
    }

    @Test
    void deveCalcularIRIntegralParaRendaAcimaDe7350() {
        double resultado = CalculadoraIR.calcularIR(8000.00);
        double esperado = 8000.00 * 0.275;

        assertEquals(esperado, resultado, 0.01);
    }
}