package com.theoffice.papeleria.TiposPago.dto;

import lombok.Data;

@Data
public class TransferenciaDTO {
    private int idTransferencia;
    private String bancoOrigen;
    private int numeroCuentaOrigen;
    private String bancoDestino;
    private int numeroCuentaDestino;
    private double monto;
}
