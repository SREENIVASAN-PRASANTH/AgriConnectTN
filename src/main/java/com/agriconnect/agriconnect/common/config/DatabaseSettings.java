package com.agriconnect.agriconnect.common.config;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

        @Validated
        @ConfigurationProperties(prefix = "spring.datasource")
        public record DatabaseSettings(
                @NotBlank(message="DB_URL is missing")
                @Pattern(regexp="^jdbc:postgresql://.+", message="DB_URL must start with jdbc:postgresql://")
                String url,

        @NotBlank(message="DB_USERNAME is missing")
        String username,

        @NotBlank(message="DB_PASSWORD is missing")
        String password
) {
}
