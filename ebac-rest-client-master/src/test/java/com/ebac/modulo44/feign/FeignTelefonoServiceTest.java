package com.ebac.modulo44.feign;

import com.ebac.modulo44.dto.Telefono;
import com.ebac.modulo44.dto.Usuario;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@Slf4j
class FeignTelefonoServiceTest {

    public static FeignTelefonoService feignTelefonoService;

    @BeforeAll
    static void setUp() {
        try {
            AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
            context.register(FeignConfiguration.class);
            context.scan("com.ebac.modulo44.feign");
            context.refresh();

            FeignTelefonoClient feignTelefonoClient = context.getBean("feignTelefonoClient", FeignTelefonoClient.class);
            String apiUrl = context.getBean("apiUrl", String.class);

            feignTelefonoService = new FeignTelefonoService(feignTelefonoClient, apiUrl);
            log.info("FeignTelefonoService inicializado correctamente");
        } catch (Exception e) {
            log.error("Error al inicializar FeignTelefonoService: {}", e.getMessage());
            throw new RuntimeException("Error en configuración de prueba", e);
        }
    }

    @Test
    public void testGetTelefonos() {
        try {
            var response = feignTelefonoService.getTelefonos();
            if (response != null && response.getResponseEntity() != null && response.getResponseEntity().getBody() != null) {
                response.getResponseEntity().getBody().forEach(System.out::println);
            } else {
                log.warn("No se encontraron teléfonos o la respuesta está vacía");
            }
        } catch (Exception e) {
            log.error("Error en testGetTelefonos: {}", e.getMessage());
        }
    }

    @Test
    public void testGetTelefonoById() {
        try {
            var response = feignTelefonoService.getTelefonoById(1);
            if (response != null && response.getResponseEntity() != null && response.getResponseEntity().getBody() != null) {
                Telefono telefono = response.getResponseEntity().getBody();
                log.info("Teléfono: {}", telefono);
            } else {
                log.warn("Teléfono con id 1 no encontrado");
            }
        } catch (Exception e) {
            log.error("Error en testGetTelefonoById: {}", e.getMessage());
        }
    }

    @Test
    public void testGetTelefonosByUsuarioId() {
        try {
            var response = feignTelefonoService.getTelefonosByUsuarioId(1);
            if (response != null && response.getResponseEntity() != null && response.getResponseEntity().getBody() != null) {
                response.getResponseEntity().getBody().forEach(System.out::println);
            } else {
                log.warn("No se encontraron teléfonos para el usuario con id 1");
            }
        } catch (Exception e) {
            log.error("Error en testGetTelefonosByUsuarioId: {}", e.getMessage());
        }
    }

    @Test
    public void testCreateTelefono() {
        try {
            Usuario usuario = Usuario.builder()
                    .idUsuario(1)
                    .nombre("Usuario Ejemplo")
                    .build();

            Telefono telefono = Telefono.builder()
                    .tipoTelefono("MOVIL")
                    .lada(52)
                    .numero("5512345678")
                    .usuario(usuario)
                    .build();

            var response = feignTelefonoService.createTelefono(telefono);
            if (response != null && response.getResponseEntity() != null && response.getResponseEntity().getBody() != null) {
                Telefono telefonoCreado = response.getResponseEntity().getBody();
                log.info("Teléfono creado: {}", telefonoCreado);
            } else {
                log.warn("No se pudo crear el teléfono - respuesta vacía");
            }
        } catch (Exception e) {
            log.error("Error en testCreateTelefono: {}", e.getMessage());
        }
    }

    @Test
    public void testUpdateTelefono() {
        try {
            Usuario usuario = Usuario.builder()
                    .idUsuario(1)
                    .nombre("Usuario Ejemplo")
                    .build();

            Telefono telefono = Telefono.builder()
                    .tipoTelefono("FIJO")
                    .lada(52)
                    .numero("5512345678")
                    .usuario(usuario)
                    .build();

            var response = feignTelefonoService.updateTelefono(1, telefono);
            if (response != null && response.getResponseEntity() != null && response.getResponseEntity().getBody() != null) {
                Telefono telefonoActualizado = response.getResponseEntity().getBody();
                log.info("Teléfono actualizado: {}", telefonoActualizado);
            } else {
                log.warn("No se pudo actualizar el teléfono - respuesta vacía");
            }
        } catch (Exception e) {
            log.error("Error en testUpdateTelefono: {}", e.getMessage());
        }
    }

    @Test
    public void testDeleteTelefono() {
        try {
            feignTelefonoService.deleteTelefono(1);
            log.info("Teléfono eliminado (si existía)");
        } catch (Exception e) {
            log.error("Error en testDeleteTelefono: {}", e.getMessage());
        }
    }
}