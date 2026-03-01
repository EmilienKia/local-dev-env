package com.github.emilienkia.localdevenv.engine;

import com.github.emilienkia.localdevenv.engine.model.EnvironmentInfo;

import java.util.List;

/**
 * Service interface for managing local development environments.
 */
public interface EnvironmentService {

    /**
     * Returns information about the current environment (JVM + OS context).
     *
     * @return the current {@link EnvironmentInfo}
     */
    EnvironmentInfo getCurrent();

    /**
     * Returns a list of all known/detected environments.
     *
     * @return a non-null, possibly empty list of {@link EnvironmentInfo}
     */
    List<EnvironmentInfo> listAll();
}

