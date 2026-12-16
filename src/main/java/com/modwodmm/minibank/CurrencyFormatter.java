package com.modwodmm.minibank;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CurrencyFormatter {

    public static String formatter(BigDecimal balance){
        if(balance.compareTo(BigDecimal.valueOf(1_000_000_000)) >= 0){
            return "$" + balance.divide(BigDecimal.valueOf(1_000_000_000), 2, RoundingMode.HALF_UP) + "B";
        }
        if(balance.compareTo(BigDecimal.valueOf(1_000_000)) >= 0){
            return "$" + balance.divide(BigDecimal.valueOf(1_000_000), 2, RoundingMode.HALF_UP) + "M";
        }
        if(balance.compareTo(BigDecimal.valueOf(1_000)) >= 0){
            return "$" + balance.divide(BigDecimal.valueOf(1_000), 2, RoundingMode.HALF_UP) + "K";
        }
        return "$" + balance.toPlainString();
    }

}
