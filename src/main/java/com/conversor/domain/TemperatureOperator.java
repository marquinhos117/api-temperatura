package com.conversor.domain;

public class TemperatureOperator {

    //celsius para kelvin: K = C + 273.15
    public static Double celsiusParaKelvin(Double celsius) {
        return celsius + 273.15;
    }

    //celsius para fahrenheit: F = (C * 9/5) + 32
    public static Double celsiusParaFahrenheit(Double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    //kelvin para celsius: C = K - 273.15
    public static Double kelvinParaCelsius(Double kelvin) {
        return kelvin - 273.15;
    }

    //kelvin para fahrenheit: F = (K - 273.15) * 9/5 + 32
    public static Double kelvinParaFahrenheit(Double kelvin) {
        return (kelvin - 273.15) * 9.0 / 5.0 + 32.0;
    }

    //fahrenheit para celsius: C = (F - 32) * 5/9
    public static Double fahrenheitParaCelsius(Double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    //fahrenheit para kelvin: K = (F - 32) * 5/9 + 273.15
    public static Double fahrenheitParaKelvin(Double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0 + 273.15;
    }
}
