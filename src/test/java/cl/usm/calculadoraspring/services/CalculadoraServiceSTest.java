package cl.usm.calculadoraspring.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraServiceSTest {

    CalculadoraServiceS calculadoraServiceS;

    @BeforeEach
    void setUp(){
        calculadoraServiceS = new CalculadoraServiceS();

    }

    @Test
    void calcularSumaOk() {
    double res = calculadoraServiceS.calcular( "+", 1, 2);
    assertEquals(3,res);
    }
    @Test
    void calcularRestaOk() {
        double res = calculadoraServiceS.calcular( "-", 2, 2);
        assertEquals(0,res);
    }

    @Test
    void calcularMultiplicacionOk() {
        double res = calculadoraServiceS.calcular( "*", 2, 2);
        assertEquals(4,res);
    }

    @Test
    void calcularDivisionOk() {
        double res = calculadoraServiceS.calcular( "/", 10, 2);
        assertEquals(5,res);
    }

    @Test
    void calcularDivision0() {
        Exception ex = assertThrows(NumberFormatException.class, ()->{
            double res = calculadoraServiceS.calcular( "/", 5,0 );
        });
        assertEquals("can't divide by zero",ex.getMessage());
    }

    @Test
    void calcularInvalido(){
        Exception ex = assertThrows(NumberFormatException.class, ()->{
            calculadoraServiceS.calcular("$", 1, 1);
        });
        assertEquals("Invalid operation",ex.getMessage());
    }
}