package fr.lns.agripartage.common;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "AgriPartage", version = "1.0",
        description = "Gestion du matériel partagé de la CUMA du Haut-Limousin"))
public class OpenApiConfig {
}