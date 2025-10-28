package io.ibnuja;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
@RequiredArgsConstructor(onConstructor_ = @Inject)
@Path("/fruits")
public class FruitResource {

    private final FruitRepository fruitRepository;

    @GET
    public Iterable<Fruit> findAll() {
        return fruitRepository.findAll().stream().map(Fruit::new).toList();
    }

    @DELETE
    @Path("{id}")
    public void delete(UUID id) {
        fruitRepository.deleteById(id);
    }

    @POST
    @Path("/name/{name}/color/{color}")
    public Fruit create(String name, String color) {
        return new Fruit(fruitRepository.save(new FruitEntity(name, color)));
    }

    @PUT
    @Path("/id/{id}/color/{color}")
    public Fruit changeColor(UUID id, String color) {
        Optional<FruitEntity> optional = fruitRepository.findById(id);
        if (optional.isPresent()) {
            FruitEntity fruit = optional.get();
            fruit.setColor(color);
            return new Fruit(fruitRepository.save(fruit));
        }

        throw new IllegalArgumentException("No Fruit with id " + id + " exists");
    }

    @GET
    @Path("/color/{color}")
    public Iterable<Fruit> findByColor(String color) {
        return fruitRepository.findByColor(color).stream().map(Fruit::new).toList();
    }
}
