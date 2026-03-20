package com.statementlabs.parking.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI parkingOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Parking Management API")
                        .description("""
                            Sistema de Gerenciamento de Estacionamento
                            
                            **Regras de Tarifa:**
                            - Primeiras 6 horas: 300 Kz/hora (proporcional)
                            - Após 6 horas: 200 Kz/hora adicional
                            - Exemplo: 8h = (6×300) + (2×200) = 2200 Kz
                            """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Statement Labs")
                                .email("tech@statementlabs.com")));
    }
}