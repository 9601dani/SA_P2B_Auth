package com.cinema.auth_identity.user.infrastructure.outputadapter.persistence;


import com.cinema.auth_identity.common.application.exception.RoleNotExist;
import com.cinema.auth_identity.common.infrastructure.annotation.PersistenceAdapter;
import com.cinema.auth_identity.role.infrastructure.output.persistence.entity.RoleDBEntity;
import com.cinema.auth_identity.role.infrastructure.output.persistence.repository.RoleDBRepository;
import com.cinema.auth_identity.user.application.ports.output.persistence.*;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import com.cinema.auth_identity.user.infrastructure.outputadapter.persistence.entity.UserDBEntity;
import com.cinema.auth_identity.user.infrastructure.outputadapter.persistence.mapper.UserMapper;
import com.cinema.auth_identity.user.infrastructure.outputadapter.persistence.repository.UserDBRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class UserRepositoryOutputAdapter implements
        FindingUserByEmailOutputPort, StoringUserOutputPort, DeleteUserOutputPort,
        FindingUserByIdOutputPort, UpdateUserOutputPort, FindingAllUserOutputPort {

    private final PasswordEncoder passwordEncoder;
    private final UserDBRepository userDBRepository;
    private final UserMapper userMapper;
    private final RoleDBRepository roleDBRepository;


    @Override
    @Transactional(readOnly = true)
    public Optional<UserEntityDomain> findByEmail(String email) {
        return this.userDBRepository.findByEmail(email, UserDBEntity.class)
                .map(userMapper::toDomain);
    }

    @Override
    public UserEntityDomain save(UserEntityDomain user) {
        RoleDBEntity roleDBEntity = this.roleDBRepository.findById(user.getRoleDomainEntity().getId())
                .orElseThrow(()-> new RoleNotExist("No existe el rol para el empleado"));

        UserDBEntity userDBEntity = this.userDBRepository.save(this.userMapper.toDBEntity(user, roleDBEntity));

        return userMapper.toDomain(userDBEntity);
    }

    //Configuraciones para el crud
    @Override
    public void deleteById(UUID id) {
        userDBRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UserEntityDomain> findById(UUID id) {
        return this.userDBRepository.findById(id)
                .map(userMapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserEntityDomain> findAll() {
        return userDBRepository.findAll().stream()
                .map(userMapper::toDomain)
                .toList();
    }

    @Override
    public UserEntityDomain update(UserEntityDomain user) {
        UserDBEntity existingUser = userDBRepository.findById(user.getId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        existingUser.setEmail(user.getEmail());
        existingUser.setFullName(user.getFullName());

        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        RoleDBEntity roleDBEntity = roleDBRepository.findById(user.getRoleDomainEntity().getId())
                .orElseThrow(() -> new RoleNotExist("No existe el rol para el empleado"));
        existingUser.setRole(roleDBEntity);

        userDBRepository.save(existingUser);

        return userMapper.toDomain(existingUser);
    }
}
