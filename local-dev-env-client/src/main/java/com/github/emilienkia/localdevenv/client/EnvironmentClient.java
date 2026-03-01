package com.github.emilienkia.localdevenv.client;

import com.github.emilienkia.localdevenv.engine.EnvironmentService;
import com.github.emilienkia.localdevenv.engine.model.EnvironmentInfo;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.util.List;

/**
 * HTTP client SDK for {@code local-dev-env-server}.
 *
 * <p>Implements {@link EnvironmentService} so it presents the same API
 * as the engine library used directly, with a transparent HTTP call
 * under the hood.
 */
public class EnvironmentClient implements EnvironmentService {

    private static final String DEFAULT_BASE_URL = "http://localhost:8080";

    private final RestClient restClient;

    /**
     * Creates a client pointing to {@value #DEFAULT_BASE_URL}.
     */
    public EnvironmentClient() {
        this(DEFAULT_BASE_URL);
    }

    /**
     * Creates a client pointing to the given base URL.
     *
     * @param baseUrl e.g. {@code http://localhost:8080}
     */
    public EnvironmentClient(String baseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    /**
     * Package-private constructor for testing with a pre-configured {@link RestClient}.
     */
    EnvironmentClient(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public EnvironmentInfo getCurrent() {
        return restClient.get()
                .uri("/api/v1/environments")
                .retrieve()
                .body(EnvironmentInfo.class);
    }

    @Override
    public List<EnvironmentInfo> listAll() {
        return restClient.get()
                .uri("/api/v1/environments/all")
                .retrieve()
                .body(new ParameterizedTypeReference<List<EnvironmentInfo>>() {});
    }
}

