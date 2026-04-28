public class CalculadoraIR {

    public static double calcularIR(double rendaMensal) {

        // B1 - Verifica faixa de isenção
        if (rendaMensal <= 5000.00) {
            return 0.0;
        }

        // B2 - Verifica faixa com desconto de 75%
        if (rendaMensal <= 5500.00) {
            return rendaMensal * 0.275 * 0.25;
        }

        // B3 - Verifica faixa com desconto de 50%
        if (rendaMensal <= 6000.00) {
            return rendaMensal * 0.275 * 0.50;
        }

        // B4 - Verifica faixa com desconto de 25%
        if (rendaMensal <= 6500.00) {
            return rendaMensal * 0.275 * 0.75;
        }

        // B5 - Verifica faixa com desconto de 10%
        if (rendaMensal <= 7350.00) {
            return rendaMensal * 0.275 * 0.90;
        }

        // B6 - Calcula IR integral
        return rendaMensal * 0.275;
    }
}