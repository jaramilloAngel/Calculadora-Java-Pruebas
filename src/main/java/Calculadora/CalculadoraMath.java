/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Calculadora;

public class CalculadoraMath {

    public static float suma(float a, float b) {
        return a + b;
    }

    public static float resta(float a, float b) {
        return a - b;
    }

    public static float multiplicacion(float a, float b) {
        return a * b;
    }

    public static float division(float a, float b) {
        if (b == 0) {
            throw new ArithmeticException("División por cero");
        }
        return a / b;
    }

    public static float potencia(float base, float exponente) {
        return (float) Math.pow(base, exponente);
    }

    public static double raiz(double n) {
        if (n < 0) {
            throw new ArithmeticException("Raíz de número negativo");
        }
        return Math.sqrt(n);
    }
    
    public double calcularIMC(double peso, double altura) {
        if (altura <= 0) return 0;
        return peso / (altura * altura);
    }
}

