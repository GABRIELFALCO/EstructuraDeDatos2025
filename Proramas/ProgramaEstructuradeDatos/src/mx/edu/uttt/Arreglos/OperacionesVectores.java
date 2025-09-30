package mx.edu.uttt.Arreglos;

import javax.swing.*;

public class OperacionesVectores {
    private double []vector;
    private final int TAMANO =5;

    public OperacionesVectores() {
        vector = new double[TAMANO];


    }
    public OperacionesVectores(double []vector) {
        this.vector = new double[vector.length] ;
        llenarVector(vector);

    }
    public void llenarVector(double []vector) {
        for (int i = 0; i < vector.length; i++) {
            this.vector[i] = vector[i];

        }
    }
    public void llenarVector() {
        int i = 0;
        do {
            this.vector[i] = Integer.parseInt(JOptionPane.showInputDialog("introduce el valor de la posicion [ "+(i+1)+"]"));

            i++;
        }while (i< this.vector.length);

    }

    public void imprimir () {
        this.toString();
    }

    public double sumarElementos () {
        double suma = 0;
        for (int i = 0; i < vector.length; i++) {
            suma += vector[i];
        }
        return suma;
    }
    public double obtenerMaximoValor() {
        double max = 0.0;
        for (int i = 0; i < vector.length; i++) {
            if (vector[i] > max) {
                max = vector[i];
            }
        }
        return max;
    }
    public double obtenerMinimoValor() {
        double min = 0.0;
        for (int i = 0; i < vector.length; i++) {
            if (vector[i] < min) {
                min = vector[i];
            }
        }
        return min;
    }
    public void cambiarTamanioArreglo(int tamanio) {
        if (vector.length < tamanio) {
            double temp[] = new double[tamanio];
        for (int i = 0; i < this.vector.length; i++) {
            temp[i] = this.vector[i];
        }
        temp = null;
        return;
    }
        System.out.println("No se puede crear un arreglo mas pequeño");
    }
    public  boolean compararArreglos (double []vector) {
        boolean isEqual = true;
        if (this.vector.length != vector.length) {
            isEqual = false;
        }else {
            for (int i = 0; i < this.vector.length && isEqual; i++) {
                if (vector[i] != this.vector[i]) {
                    isEqual = false;
                }
            }
            }
        return isEqual;
        }
    }



