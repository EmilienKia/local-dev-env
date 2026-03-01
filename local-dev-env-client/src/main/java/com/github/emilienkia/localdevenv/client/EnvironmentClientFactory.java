package com.github.emilienkia.localdevenv.client;

/**
 * Factory / configuration helper for {@link EnvironmentClient}.
 *
 * <p>Spring users can expose this as a {@code @Bean}:
 * <pre>{@code
 *   @Bean
 *   public EnvironmentClient environmentClient(
 *           @Value("${lde.server.url:http://localhost:8080}") String serverUrl) {
 *       return EnvironmentClientFactory.create(serverUrl);
 *   }
 * }</pre>
 */
public final class EnvironmentClientFactory {

    private EnvironmentClientFactory() {}

    /**
     * Creates a client with the default base URL ({@code http://localhost:8080}).
     */
    public static EnvironmentClient create() {
        return new EnvironmentClient();
    }

    /**
     * Creates a client pointing to the given base URL.
     *
     * @param baseUrl e.g. {@code http://my-host:8080}
     */
    public static EnvironmentClient create(String baseUrl) {
        return new EnvironmentClient(baseUrl);
    }
}

