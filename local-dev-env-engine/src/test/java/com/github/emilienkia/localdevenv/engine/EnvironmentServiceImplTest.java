package com.github.emilienkia.localdevenv.engine;

import com.github.emilienkia.localdevenv.engine.model.EnvironmentInfo;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("EnvironmentServiceImpl")
class EnvironmentServiceImplTest {

    private EnvironmentServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new EnvironmentServiceImpl();
    }

    @Test
    @DisplayName("getCurrent() returns a non-null EnvironmentInfo")
    void getCurrent_returnsNonNull() {
        EnvironmentInfo info = service.getCurrent();
        assertThat(info).isNotNull();
    }

    @Test
    @DisplayName("getCurrent() contains the Java version")
    void getCurrent_containsJavaVersion() {
        EnvironmentInfo info = service.getCurrent();

        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(info.version())
                .as("version")
                .isNotBlank()
                .isEqualTo(System.getProperty("java.version"));
        softly.assertThat(info.name())
                .as("name")
                .isNotBlank()
                .contains(System.getProperty("java.version"));
        softly.assertAll();
    }

    @Test
    @DisplayName("getCurrent() exposes environment variables")
    void getCurrent_exposesEnvVariables() {
        EnvironmentInfo info = service.getCurrent();

        assertThat(info.variables())
                .as("variables map")
                .isNotNull()
                .isNotEmpty();
    }

    @Test
    @DisplayName("listAll() returns a list containing at least the current environment")
    void listAll_containsCurrentEnvironment() {
        List<EnvironmentInfo> all = service.listAll();

        assertThat(all)
                .as("listAll()")
                .isNotNull()
                .isNotEmpty()
                .anySatisfy(env -> assertThat(env.version())
                        .isEqualTo(System.getProperty("java.version")));
    }
}

