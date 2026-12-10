package lk.clean.architecture.cart.api.infrastructure.persistence;

import lk.clean.architecture.cart.api._domain.models.User;
import lk.clean.architecture.cart.api._domain.repositories.UserRepository;
import lk.clean.architecture.cart.api.infrastructure.persistence.entities.UserEntity;
import lk.clean.architecture.cart.api.infrastructure.persistence.jpa.UserJpaRepository;
import lk.clean.architecture.cart.api.infrastructure.persistence.persistenceMappers.PersistenceMapper;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public class UserRepositoryImpl implements UserRepository {

    private final UserJpaRepository userJpaRepository;
    private final PersistenceMapper persistenceMapper;

    public UserRepositoryImpl(
            UserJpaRepository userJpaRepository,
            PersistenceMapper persistenceMapper
    ) {
        this.userJpaRepository = userJpaRepository;
        this.persistenceMapper = persistenceMapper;
    }

    //check user email existence
    @Override
    public boolean existsByEmail(String email) {
        return userJpaRepository.existsByEmail(email);
    }

    //user find by email
    @Override
    public Optional<User> findByEmail(String email) {
        return userJpaRepository.findByEmail(email)
                .map(persistenceMapper::toUserDomainModel);
    }

    //user find by Id
    @Override
    public Optional<User> findById(UUID userId) {
        return userJpaRepository.findById(userId)
                .map(persistenceMapper::toUserDomainModel);
    }


    //save user
    @Override
    public User save(User user) {
        UserEntity userEntity = persistenceMapper.toUserEntity(user);

        LocalDateTime now = LocalDateTime.now();
        userJpaRepository.findById(userEntity.getUserId())
                .ifPresentOrElse(
                        existing -> userEntity.setCreatedAt(existing.getCreatedAt()),
                        () -> userEntity.setCreatedAt(now)
                );
        userEntity.setUpdatedAt(now);

        UserEntity savedEntity = userJpaRepository.save(userEntity);
        return persistenceMapper.toUserDomainModel(savedEntity);
    }
}