/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.calculadora.Funcion;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Pablo
 */
public class Operaciones {

    public double calcular(String panelParaResolver){

        List<Double> numeros = new ArrayList<>();
        List<Character> operadores = new ArrayList<>();
        String numeroActual = "";

        // separar numeros y operadores
        for (char caracter : panelParaResolver.toCharArray()) {

            if (Character.isDigit(caracter) || caracter == '.') {
                numeroActual += caracter;
            } else {
                if(!numeroActual.isEmpty()){
                    numeros.add(Double.parseDouble(numeroActual));
                    numeroActual = "";
                }
                operadores.add(caracter);
            }
        }

        if(!numeroActual.isEmpty()){
            numeros.add(Double.parseDouble(numeroActual));
        }

        // resolver * y /
        for (int i = 0; i < operadores.size(); i++) {
            char op = operadores.get(i);

            if (op == '*' || op == '/') {
                double a = numeros.get(i);
                double b = numeros.get(i + 1);
                double resultado = 0;

                if (op == '*') {
                    resultado = a * b;
                }

                if (op == '/') {
                    if(b == 0){
                        throw new ArithmeticException("No se puede dividir por 0");
                    }
                    resultado = a / b;
                }

                numeros.set(i, resultado);
                numeros.remove(i + 1);
                operadores.remove(i);

                i--;
            }
        }

        // resolver + y -
        double resultadoFinal = numeros.get(0);

        for (int i = 0; i < operadores.size(); i++) {
            char op = operadores.get(i);
            double b = numeros.get(i + 1);

            if (op == '+') resultadoFinal += b;
            if (op == '-') resultadoFinal -= b;
        }

        return resultadoFinal;
    }
}