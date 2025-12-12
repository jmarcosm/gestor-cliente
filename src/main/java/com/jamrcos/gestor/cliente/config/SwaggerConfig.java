package com.jamrcos.gestor.cliente.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger. v3.oas.models. info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework. context.annotation.Bean;
import org.springframework.context.annotation. Configuration;

/**
 * Configuración de Swagger/OpenAPI para documentación de la API.
 * 
 * Genera documentación interactiva accesible en /swagger-ui.html
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestión de Clientes")
                        .version("1.0.0")
                        .description("Microservicio para gestión de clientes con cálculo de métricas y proyecciones.\n\n" +
                                   "**Credenciales de prueba:**\n" +
                                   "- Usuario: `admin`\n" +
                                   "- Contraseña: `admin123`\n\n" +
                                   "**Pasos para usar la API:**\n" +
                                   "1. Obtener token JWT desde `/api/v1/auth/login`\n" +
                                   "2. Hacer clic en 'Authorize' y pegar el token\n" +
                                   "3. Usar los endpoints protegidos")
                        .contact(new Contact()
                                .name("Equipo de Desarrollo")
                                .email("dev@empresa.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                . type(SecurityScheme.Type. HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("Ingrese el token JWT obtenido del endpoint de login")));
    }
}