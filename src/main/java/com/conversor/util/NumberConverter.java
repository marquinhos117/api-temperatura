package com.conversor.util;

public class NumberConverter {

    private NumberConverter() {}

    //tenta converter o valor que veio da URL para Double
    //se nao for numero retorna null
    public static Double toDouble(String valor) {
        try {
            return Double.parseDouble(valor);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
