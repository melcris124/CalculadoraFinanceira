package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraFinanceiraTest {

    CalculadoraFinanceira calc = new CalculadoraFinanceira();

    // -------------------------
    // calcularDesconto
    // -------------------------

    @Test
    void deveCalcularDescontoCorretamente() {
        double resultado = calc.calcularDesconto(100, 10);
        assertEquals(90, resultado, 0.001);
    }

    @Test
    void deveRetornarMesmoValorQuandoPercentualZero() {
        double resultado = calc.calcularDesconto(100, 0);
        assertEquals(100, resultado, 0.001);
    }

    @Test
    void deveLancarExcecaoParaValoresNegativos() {
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calcularDesconto(-100, 10);
        });
    }

    // -------------------------
    // calcularJurosSimples
    // -------------------------

    @Test
    void deveCalcularJurosSimples() {
        double resultado = calc.calcularJurosSimples(1000, 0.1, 2);
        assertEquals(200, resultado, 0.001);
    }

    @Test
    void deveLancarExcecaoParaValoresInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calcularJurosSimples(0, 0.1, 2);
        });
    }

    // -------------------------
    // calcularMedia
    // -------------------------

    @Test
    void deveCalcularMediaCorretamente() {
        double[] valores = {10, 20, 30};
        double resultado = calc.calcularMedia(valores);
        assertEquals(20, resultado);
    }

    @Test
    void deveLancarExcecaoParaListaVazia() {
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calcularMedia(new double[]{});
        });
    }

    @Test
    void deveLancarExcecaoParaListaNula() {
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calcularMedia(null);
        });
    }

    // -------------------------
    // ehAprovado
    // -------------------------

    @Test
    void deveRetornarTrueParaNotaMaiorQue6() {
        assertTrue(calc.ehAprovado(7));
    }

    @Test
    void deveRetornarTrueParaNotaIgualA6() {
        assertTrue(calc.ehAprovado(6));
    }

    @Test
    void deveRetornarFalseParaNotaMenorQue6() {
        assertFalse(calc.ehAprovado(5));
    }
}
