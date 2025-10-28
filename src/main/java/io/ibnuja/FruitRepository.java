package io.ibnuja;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface FruitRepository extends JpaRepository<FruitEntity, UUID> {

    List<FruitEntity> findByName(String name);

    List<FruitEntity> findByColor(String color);
}
