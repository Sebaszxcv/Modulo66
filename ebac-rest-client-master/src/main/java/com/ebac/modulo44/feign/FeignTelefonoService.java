package com.ebac.modulo44.feign;

import com.ebac.modulo44.dto.ResponseWrapper;
import com.ebac.modulo44.dto.Telefono;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class FeignTelefonoService {

    public final FeignTelefonoClient feignTelefonoClient;
    public final String apiUrl;

    @Autowired
    public FeignTelefonoService(FeignTelefonoClient feignTelefonoClient, String apiUrl) {
        this.feignTelefonoClient = feignTelefonoClient;
        this.apiUrl = apiUrl;
    }

    public ResponseWrapper<List<Telefono>> getTelefonos() {
        log.info("Obteniendo teléfonos desde la api {}", apiUrl);
        return feignTelefonoClient.getTelefonos();
    }

    public ResponseWrapper<Telefono> getTelefonoById(int id) {
        log.info("Obteniendo teléfono con id {}", id);

        ResponseWrapper<Telefono> response = feignTelefonoClient.getTelefonoById(id);

        // Validación cuando el teléfono no existe
        if (response == null || !response.isSuccess() || response.getResponseEntity() == null || response.getResponseEntity().getBody() == null) {
            log.warn("Teléfono con id {} no encontrado", id);
        }

        return response;
    }

    public ResponseWrapper<List<Telefono>> getTelefonosByUsuarioId(int usuarioId) {
        log.info("Obteniendo teléfonos para usuario con id {}", usuarioId);
        return feignTelefonoClient.getTelefonosByUsuarioId(usuarioId);
    }

    public ResponseWrapper<Telefono> createTelefono(Telefono telefono) {
        log.info("Creando teléfono {}", telefono);

        // Validaciones
        if (telefono == null) {
            throw new IllegalArgumentException("El teléfono no puede ser nulo");
        }

        if (telefono.getNumero() == null || telefono.getNumero().trim().isEmpty()) {
            throw new IllegalArgumentException("El número de teléfono es requerido");
        }

        return feignTelefonoClient.createTelefono(telefono);
    }

    public ResponseWrapper<Telefono> updateTelefono(int id, Telefono telefono) {
        log.info("Actualizando teléfono con id {}", id);

        // Validaciones
        if (id <= 0) {
            throw new IllegalArgumentException("ID debe ser mayor a 0");
        }

        if (telefono == null) {
            throw new IllegalArgumentException("El teléfono no puede ser nulo");
        }

        return feignTelefonoClient.updateTelefono(telefono, id);
    }

    public void deleteTelefono(int id) {
        log.info("Eliminando teléfono con id {}", id);

        if (id <= 0) {
            throw new IllegalArgumentException("ID debe ser mayor a 0");
        }

        feignTelefonoClient.deleteTelefono(id);
    }
}