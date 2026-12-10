package lk.clean.architecture.cart.api._domain.repositories;

import lk.clean.architecture.cart.api._domain.models.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {

    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);

    Optional<User> findById(UUID userId);

    User save(User user);
}
