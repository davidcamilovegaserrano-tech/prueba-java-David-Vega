package com.campuslands.tienda.util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class Formato {
     private static final DecimalFormat MONEDA; 

    static {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols();
        simbolos.setGroupingSeparator('.');
        simbolos.setDecimalSeparator(',');
        MONEDA = new DecimalFormat("#,##0", simbolos);
    }

    private Formato() {
    }

    public static String moneda(double valor) {
        return "$ " + MONEDA.format(valor);
    }
}
