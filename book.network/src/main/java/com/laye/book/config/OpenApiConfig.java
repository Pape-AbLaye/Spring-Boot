package com.laye.book.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
    info = @Info(
            contact = @Contact(
                    name = "Alibou",
                    email = "ablayendiayebus@gmail.com",
                    url = "https://aliboucoding.com/courses"
            ),
            description = "OpenAPI documentation for Spring security",
            title = "OpenApi specification - Alibou",
            version = "1.0",
            license = @License(
                    name = "Licence name",
                    url = "https://some-url.com"
            ),
            termsOfService = "Terms of service"
    ),
    servers = {
            @Server(
                    description = "Local ENV",
                    url = "https://localhost:8088/api/v1"
            ),
            @Server(
                    description = "PROD ENV",
                    url = "https://laye.com/course" // that's not a real One but just for explanation
            )
    },
        security = {
            @SecurityRequirement(
                    name = "bearerAuth"
            )
        }
)
@SecurityScheme(
        name = "bearerAuth", //same name than in the one SecurityRequirement
        description = "JWT auth description",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {
}
