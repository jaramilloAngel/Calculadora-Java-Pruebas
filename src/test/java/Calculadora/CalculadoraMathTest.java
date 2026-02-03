package Calculadora;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.CsvFileSource;

public class CalculadoraMathTest {

    //Para la suma
    @ParameterizedTest
    @CsvSource({
        "2,3,5",
        "10,5,15",
        "-2,4,2",
        "0,0,0",
        "1.5,2.5,4"
    })
    void testSuma(float a, float b, float esperado) {
        assertEquals(esperado, CalculadoraMath.suma(a, b), 0.001);
    }

    //Para la resta 
    @ParameterizedTest
    @CsvSource({
        "5,3,2",
        "10,5,5",
        "-2,4,-6",
        "0,5,-5",
        "2.5,1.5,1"
    })
    void testResta(float a, float b, float esperado) {
        assertEquals(esperado, CalculadoraMath.resta(a, b), 0.001);
    }

    // PARA la multiplicación
    @ParameterizedTest
    @CsvSource({
        "2,3,6",
        "5,0,0",
        "-2,4,-8",
        "1.5,2,3",
        "10,10,100"
    })
    void testMultiplicacion(float a, float b, float esperado) {
        assertEquals(esperado, CalculadoraMath.multiplicacion(a, b), 0.001);
    }

    // Para la división
    @ParameterizedTest
    @CsvSource({
        "10,2,5",
        "9,3,3",
        "-8,2,-4",
        "5,2,2.5",
        "1,4,0.25"
    })
    void testDivision(float a, float b, float esperado) {
        assertEquals(esperado, CalculadoraMath.division(a, b), 0.001);
    }

    // potencia con un archivo
    @ParameterizedTest
    @CsvFileSource(resources = "/potencias.csv", numLinesToSkip = 1)
    void testPotencia(float base, float exp, float esperado) {
        assertEquals(esperado, CalculadoraMath.potencia(base, exp), 0.001);
    }

    //Para la raiz
    @ParameterizedTest
    @CsvSource({
        "4,2",
        "9,3",
        "16,4",
        "25,5",
        "1,1"
    })
    void testRaiz(double n, double esperado) {
        assertEquals(esperado, CalculadoraMath.raiz(n), 0.001);
    }
    
    //Para el índice de masa corporal
    @DisplayName("Prueba de cálculo de IMC estándar")
    public void testCalcularIMC() {
        CalculadoraMath math = new CalculadoraMath();
        double peso = 70.0;
        double altura = 1.75;
        double esperado = 22.86; 
    
        double actual = math.calcularIMC(peso, altura);
        assertEquals(esperado, actual, 0.01, "El cálculo del IMC no coincide");
    }
}

