package com.ebac.modulo44.feign;

import com.ebac.modulo44.dto.ResponseWrapper;
import com.ebac.modulo44.dto.Usuario;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Slf4j
public class FeignService {

    public final FeignApiClient feignApiClient;
    public final String apiUrl;

    @Autowired
    public FeignService(FeignApiClient FeignApiClient, String apiUrl) {
        this.feignApiClient = FeignApiClient;
        this.apiUrl = apiUrl;
    }

    public ResponseWrapper<List<Usuario>> getUsers() {
        log.info("Obteniendo usuarios desde la api {}", apiUrl);
        return feignApiClient.getUsers();
    }

    public ResponseWrapper<Usuario> getUserById(int id) {
        log.info("Obteniendo usuario con id {}", id);

        // Validación cuando el usuario no existe - COMPLETADO
        ResponseWrapper<Usuario> response = feignApiClient.getUserById(id);

        if (response == null) {
            log.error("Error: Respuesta nula para el usuario con id {}", id);
            throw new RuntimeException("No se pudo obtener respuesta del servidor");
        }

        if (!response.isSuccess()) {
            log.warn("Usuario con id {} no encontrado. Mensaje: {}", id, response.getMessage());
        } else if (response.getResponseEntity() == null || response.getResponseEntity().getBody() == null) {
            log.warn("Usuario con id {} no encontrado - cuerpo de respuesta vacío", id);
            response.setSuccess(false);
            response.setMessage("Usuario no encontrado");
        } else {
            log.info("Usuario encontrado: {}", response.getResponseEntity().getBody().getNombre());
        }

        return response;
    }

    public ResponseWrapper<Usuario> createUser(Usuario user) {
        log.info("Creando usuario {}", user);

        // Validaciones adicionales
        if (user == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }

        if (user.getNombre() == null || user.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del usuario es requerido");
        }

        if (user.getEdad() <= 0) {
            throw new IllegalArgumentException("La edad debe ser mayor a 0");
        }

        return feignApiClient.createUser(user);
    }

    public ResponseWrapper<Usuario> updateUser(int id, Usuario user) {
        log.info("Actualizando usuario {}", user.getNombre());

        // Validaciones adicionales
        if (id <= 0) {
            throw new IllegalArgumentException("ID debe ser mayor a 0");
        }

        if (user == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }

        if (user.getNombre() == null || user.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del usuario es requerido");
        }

        return feignApiClient.updateUser(user, id);
    }

    public void deleteUser(int id) {
        log.info("Eliminando usuario con id {}", id);

        // Validación adicional
        if (id <= 0) {
            throw new IllegalArgumentException("ID debe ser mayor a 0");
        }

        feignApiClient.deleteUser(id);
    }
}