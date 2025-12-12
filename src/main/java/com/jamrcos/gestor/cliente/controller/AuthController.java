package com.jamrcos.gestor.cliente.controller;

import com.jamrcos.gestor.cliente.dto.AuthRequestDTO;
import com.jamrcos.gestor.cliente.dto.AuthResponseDTO;
import com.jamrcos.gestor.cliente.exception.ErrorResponse;
import com.jamrcos.gestor.cliente.service.JwtService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io. swagger.v3.oas. annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j. Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework. security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation. PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework. web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador para autenticación y generación de tokens JWT.
 * 
 * Proporciona endpoints públicos para login y obtención de tokens.
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Autenticación", description = "API de autenticación y generación de tokens JWT")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/login")
    @Operation(summary = "Autenticar usuario", 
               description = "Genera un token JWT para acceder a los endpoints protegidos.  " +
                           "Credenciales por defecto: username=admin, password=admin123")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Autenticación exitosa",
                     content = @Content(schema = @Schema(implementation = AuthResponseDTO. class))),
        @ApiResponse(responseCode = "401", description = "Credenciales inválidas",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody AuthRequestDTO request) {
        log.info("POST /api/v1/auth/login - Intento de login para usuario: {}", request.getUsername());
        
        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );
            
            String token = jwtService.generateToken(authentication.getName());
            
            log.info("Login exitoso para usuario: {}", request.getUsername());
            
            return ResponseEntity.ok(AuthResponseDTO.builder()
                    .token(token)
                    .type("Bearer")
                    .username(authentication.getName())
                    .build());
                    
        } catch (BadCredentialsException e) {
            log.error("Credenciales inválidas para usuario: {}", request.getUsername());
            throw e;
        }
    }
}