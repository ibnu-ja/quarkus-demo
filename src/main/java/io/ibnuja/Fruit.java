package io.ibnuja;

import jakarta.annotation.Nonnull;

import java.io.Serial;
import java.io.Serializable;
import java.util.UUID;

public record Fruit(UUID id, String name, String color) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    public Fruit(@Nonnull FruitEntity entity) {
        this(entity.getId(), entity.getName(), entity.getColor());
    }
}
