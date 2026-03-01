package com.github.emilienkia.localdevenv.client;

import com.github.emilienkia.localdevenv.engine.model.EnvironmentInfo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

@DisplayName("EnvironmentClient")
class EnvironmentClientTest {

    private static final String BASE_URL = "http://localhost:8080";

    @Test
    @DisplayName("getCurrent() deserialises JSON response into EnvironmentInfo")
    void getCurrent_deserialisesResponse() {
        String json = """
                {"name":"Linux / Java 21","version":"21","variables":{"HOME":"/root"}}
                """;

        // Spring's RestClient test support
        org.springframework.web.client.RestTemplate template =
                new org.springframework.web.client.RestTemplate();
        MockRestServiceServer server = MockRestServiceServer.bindTo(template).build();
        server.expect(requestTo(BASE_URL + "/api/v1/environments"))
                .andRespond(withSuccess(json, MediaType.APPLICATION_JSON));

        RestClient restClient = RestClient.builder(template)
                .baseUrl(BASE_URL)
                .build();
        EnvironmentClient client = new EnvironmentClient(restClient);

        EnvironmentInfo info = client.getCurrent();

        assertThat(info).isNotNull();
        assertThat(info.name()).isEqualTo("Linux / Java 21");
        assertThat(info.version()).isEqualTo("21");
        assertThat(info.variables()).containsEntry("HOME", "/root");

        server.verify();
    }

    @Test
    @DisplayName("listAll() deserialises JSON array into List<EnvironmentInfo>")
    void listAll_deserialisesResponse() {
        String json = """
                [{"name":"Linux / Java 21","version":"21","variables":{}}]
                """;

        org.springframework.web.client.RestTemplate template =
                new org.springframework.web.client.RestTemplate();
        MockRestServiceServer server = MockRestServiceServer.bindTo(template).build();
        server.expect(requestTo(BASE_URL + "/api/v1/environments/all"))
                .andRespond(withSuccess(json, MediaType.APPLICATION_JSON));

        RestClient restClient = RestClient.builder(template)
                .baseUrl(BASE_URL)
                .build();
        EnvironmentClient client = new EnvironmentClient(restClient);

        List<EnvironmentInfo> all = client.listAll();

        assertThat(all).hasSize(1);
        assertThat(all.get(0).name()).isEqualTo("Linux / Java 21");

        server.verify();
    }
}

