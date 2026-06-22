package com.conversor.controller;

import com.conversor.domain.TemperatureOperator;
import com.conversor.exception.UnsupportedTemperatureTargetException;
import com.conversor.util.NumberConverter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//controller com os endpoints de conversao de temperatura
@RestController
@RequestMapping("/conversor")
public class ConversorController {

    //valida o valor da URL, se nao for numero lanca a excecao
    private Double validar(String valor) {
        Double numero = NumberConverter.toDouble(valor);
        if (numero == null) {
            throw new UnsupportedTemperatureTargetException(
                "Valor '" + valor + "' invalido. Informe um numero real."
            );
        }
        return numero;
    }

    //GET /conversor/celsiusParaKelvin/{valor}
    @GetMapping("/celsiusParaKelvin/{valor}")
    public Double celsiusParaKelvin(@PathVariable String valor) {
        Double celsius = validar(valor);
        return TemperatureOperator.celsiusParaKelvin(celsius);
    }

    //GET /conversor/celsiusParaFahrenheit/{valor}
    @GetMapping("/celsiusParaFahrenheit/{valor}")
    public Double celsiusParaFahrenheit(@PathVariable String valor) {
        Double celsius = validar(valor);
        return TemperatureOperator.celsiusParaFahrenheit(celsius);
    }

    //GET /conversor/kelvinParaCelsius/{valor}
    @GetMapping("/kelvinParaCelsius/{valor}")
    public Double kelvinParaCelsius(@PathVariable String valor) {
        Double kelvin = validar(valor);
        return TemperatureOperator.kelvinParaCelsius(kelvin);
    }

    //GET /conversor/kelvinParaFahrenheit/{valor}
    @GetMapping("/kelvinParaFahrenheit/{valor}")
    public Double kelvinParaFahrenheit(@PathVariable String valor) {
        Double kelvin = validar(valor);
        return TemperatureOperator.kelvinParaFahrenheit(kelvin);
    }

    //GET /conversor/fahrenheitParaCelsius/{valor}
    @GetMapping("/fahrenheitParaCelsius/{valor}")
    public Double fahrenheitParaCelsius(@PathVariable String valor) {
        Double fahrenheit = validar(valor);
        return TemperatureOperator.fahrenheitParaCelsius(fahrenheit);
    }

    //GET /conversor/fahrenheitParaKelvin/{valor}
    @GetMapping("/fahrenheitParaKelvin/{valor}")
    public Double fahrenheitParaKelvin(@PathVariable String valor) {
        Double fahrenheit = validar(valor);
        return TemperatureOperator.fahrenheitParaKelvin(fahrenheit);
    }
}
