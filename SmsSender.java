package com.monedero.digital.service.adapter;

import java.math.BigDecimal;


public interface BancoAdapter {

    /** Conecta / valida la cuenta con el banco externo */
    boolean connectAccount(String accountNumber);

    /** Consulta el saldo real en el banco externo */
    BigDecimal consultBalance(String accountNumber);

    /** Nombre del banco */
    String getBankName();
}