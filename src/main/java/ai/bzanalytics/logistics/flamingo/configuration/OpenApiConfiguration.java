package ai.bzanalytics.logistics.flamingo.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfiguration {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .servers(defineServers())
                .info(apiInfo());
    }

    private Info apiInfo() {
        return new Info()
                .title("Flamingo API")
                .description("Flamingo API documentation")
                .version("0.0.1")
                .contact(apiContact())
                .license(apiLicence());
    }

    private License apiLicence() {
        return new License()
                .name("Closed Licence")
                .url("https://www.bzanalytics.ai/");
    }

    private Contact apiContact() {
        return new Contact()
                .name("Rejinsha Shahudeen")
                .email("Rejinshalb@gmail.com")
                .url("https://github.com/Rejinsha");
    }

    private List<Server> defineServers() {
        return List.of(
                new Server().url("http://localhost:8080").description("Local Server"),
                new Server().url("https://api.flamingo.bzanalytics.ai").description("Development Server")
        );
    }
}
