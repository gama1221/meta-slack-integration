package com.cbe.smps.common.config;


import com.cbe.smps.common.dtos.ResponseDTO;

import io.swagger.v3.core.converter.AnnotatedType;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;

import java.util.List;

import static io.swagger.v3.core.converter.ModelConverters.getInstance;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;


public class CommonConfig {
    private final String tokenSecret;

    public CommonConfig(String tokenSecret) {
        this.tokenSecret = tokenSecret;
    }

    @Bean
    public OpenAPI baseOpenAPI(String description, String version) {
        Schema<?> schema = getInstance().resolveAsResolvedSchema(new AnnotatedType(ResponseDTO.class)).schema;
        ApiResponse badReq = new ApiResponse().content(
                new Content().addMediaType(APPLICATION_JSON_VALUE, new MediaType().schema(schema))
        ).description("Bad Request");

        ApiResponse unauthorized = new ApiResponse().content(
                new Content().addMediaType(APPLICATION_JSON_VALUE, new MediaType().schema(schema))
        ).description("Unauthorized Request");

        ApiResponse forbidden = new ApiResponse().content(
                new Content().addMediaType(APPLICATION_JSON_VALUE, new MediaType().schema(schema))
        ).description("Forbidden Request");

        ApiResponse notFound = new ApiResponse().content(
                new Content().addMediaType(APPLICATION_JSON_VALUE, new MediaType().schema(schema))
        ).description("Not Found");

        ApiResponse conflict = new ApiResponse().content(
                new Content().addMediaType(APPLICATION_JSON_VALUE, new MediaType().schema(schema))
        ).description("Conflict");

        ApiResponse serverError = new ApiResponse().content(
                new Content().addMediaType(APPLICATION_JSON_VALUE, new MediaType().schema(schema))
        ).description("Internal Server Error");

        Components components = new Components();
        components.addResponses("badRequest", badReq);
        components.addResponses("unauthorized", unauthorized);
        components.addResponses("forbidden", forbidden);
        components.addResponses("notFound", notFound);
        components.addResponses("conflict", conflict);
        components.addResponses("internalError", serverError);

        return new OpenAPI().info(new Info()
                .title(description)
                .version(version)
                .contact(new Contact()
                        .email("info@cbe.com.et.et")
                        .name("CBE")
                        .url("https://combank.cbe.com.et")
                )
                .termsOfService("https://swagger.io/terms/")
                .license(new License()
                        .name("Apache 3.0")
                        .url("https://springdoc.org")
                )
        ).servers(List.of(new Server().url("/").description(description))).components(components);
    }
}
