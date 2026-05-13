/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadora;

import com.mycompany.calculadora.Funcion.Operaciones;
import com.mycompany.calculadora.Interfaz.Pantalla;

/**
 *
 * @author Pablo
 */
public class Calculadora {

    public static void main(String[] args) {
        Operaciones calculadora = new Operaciones();
        Pantalla pantalla = new Pantalla(calculadora);
        pantalla.setVisible(true);
        pantalla.setLocationRelativeTo(null);
        pantalla.setResizable(false);
    }
}
