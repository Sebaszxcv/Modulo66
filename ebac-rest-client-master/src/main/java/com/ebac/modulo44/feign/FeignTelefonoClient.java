package com.ebac.modulo44.feign;

import com.ebac.modulo44.dto.ResponseWrapper;
import com.ebac.modulo44.dto.Telefono;
import feign.Headers;
import feign.Param;
import feign.RequestLine;

import java.util.List;

public interface FeignTelefonoClient {

    @RequestLine("GET /telefonos")
    ResponseWrapper<List<Telefono>> getTelefonos();

    @RequestLine("GET /telefonos/{id}")
    ResponseWrapper<Telefono> getTelefonoById(@Param("id") int id);

    @RequestLine("GET /telefonos/usuario/{usuarioId}")
    ResponseWrapper<List<Telefono>> getTelefonosByUsuarioId(@Param("usuarioId") int usuarioId);

    @RequestLine("POST /telefonos")
    @Headers({"Content-Type: application/json"})
    ResponseWrapper<Telefono> createTelefono(Telefono telefono);

    @RequestLine("PUT /telefonos/{id}")
    @Headers({"Content-Type: application/json"})
    ResponseWrapper<Telefono> updateTelefono(Telefono telefono, @Param("id") int id);

    @RequestLine("DELETE /telefonos/{id}")
    void deleteTelefono(@Param("id") int id);
}