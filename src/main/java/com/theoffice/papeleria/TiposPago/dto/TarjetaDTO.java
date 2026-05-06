package com.theoffice.papeleria.TiposPago.dto;

import lombok.Data;

@Data
public class TarjetaDTO {
    private int idTarjeta;
    private String ultimosCuatro;
    private String nombreTitular;
}
