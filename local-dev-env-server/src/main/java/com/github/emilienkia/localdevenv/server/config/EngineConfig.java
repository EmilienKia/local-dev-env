package com.github.emilienkia.localdevenv.server.config;

import com.github.emilienkia.localdevenv.engine.EnvironmentService;
import com.github.emilienkia.localdevenv.engine.EnvironmentServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EngineConfig {

    @Bean
    public EnvironmentService environmentService() {
        return new EnvironmentServiceImpl();
    }
}

