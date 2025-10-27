package com.ebac.modulo44.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Telefono {
    private int idTelefono;
    private String tipoTelefono;
    private int lada;
    private String numero;
    private Usuario usuario;
}