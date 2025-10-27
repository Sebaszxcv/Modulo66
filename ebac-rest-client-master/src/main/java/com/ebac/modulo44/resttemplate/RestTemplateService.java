package com.ebac.modulo44.resttemplate;

import com.ebac.modulo44.dto.ResponseWrapper;
import com.ebac.modulo44.dto.Usuario;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class RestTemplateService {

    private final RestTemplateClient restTemplateClient;
    private final ObjectMapper objectMapper;

    public RestTemplateService(RestTemplateClient restTemplateClient, ObjectMapper objectMapper) {
        this.restTemplateClient = restTemplateClient;
        this.objectMapper = objectMapper;
    }

    public void getUsers() throws JsonProcessingException {
        String users = restTemplateClient.getUsers();

        ResponseWrapper<List<Usuario>> usuarios = objectMapper.readValue(users, new TypeReference<>() {});

        if (usuarios.isSuccess()) {
            log.info(usuarios.getMessage());
            usuarios.getResponseEntity().getBody().forEach(System.out::println);
        }
    }

    public void getUserById(int id) throws JsonProcessingException {
        String user = restTemplateClient.getUserById(id);

        // Código faltante - COMPLETADO
        ResponseWrapper<Usuario> usuarioWrapper = objectMapper.readValue(user, new TypeReference<ResponseWrapper<Usuario>>() {});

        if (usuarioWrapper.isSuccess()) {
            log.info(usuarioWrapper.getMessage());
            log.info("Usuario: {}", usuarioWrapper.getResponseEntity().getBody());
        } else {
            log.error("Error al obtener usuario: {}", usuarioWrapper.getMessage());
        }
    }

    public void createUser(Usuario usuario) {
        String usuarioCreado = restTemplateClient.createUser(usuario);

        // Completar para mapear a un objeto Usuario utilizando el objectMapper - COMPLETADO
        try {
            ResponseWrapper<Usuario> responseWrapper = objectMapper.readValue(usuarioCreado, new TypeReference<ResponseWrapper<Usuario>>() {});
            if (responseWrapper.isSuccess()) {
                log.info("Usuario creado: {}", responseWrapper.getResponseEntity().getBody());
            } else {
                log.error("Error al crear usuario: {}", responseWrapper.getMessage());
            }
        } catch (JsonProcessingException e) {
            log.error("Error al parsear respuesta: {}", e.getMessage());
        }
    }

    public void updateUser(Usuario usuario, long id) {
        String usuarioActualizado = restTemplateClient.updateUserById(usuario, id);
        log.info("Usuario actualizado: {}", usuarioActualizado);
    }

    public void deleteUser(long id) {
        String usuarioEliminado = restTemplateClient.deleteUserById(id);
        log.info("Usuario eliminado: {}", usuarioEliminado);
    }
}