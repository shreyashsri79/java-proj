package edu.ccrm.service;

import java.util.List;
import java.util.Optional;

/**
 * A functional interface for searching entities.
 * @param <T> The type of entity.
 * @param <ID> The type of the entity's identifier.
 */
@FunctionalInterface
public interface Searchable<T, ID> {
    Optional<T> findById(ID id);

    /**
     * Default method to demonstrate diamond problem resolution.
     * If another interface had a method with the same signature,
     * the implementing class would have to explicitly override it.
     */
    default void performSearchAnalytics() {
        System.out.println("Performing basic search analytics...");
    }
}
