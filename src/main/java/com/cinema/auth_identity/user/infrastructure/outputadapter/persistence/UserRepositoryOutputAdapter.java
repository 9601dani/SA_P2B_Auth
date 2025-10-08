package com.cinema.auth_identity.user.infrastructure.outputadapter.persistence;


import com.cinema.auth_identity.common.application.exception.RoleNotExist;
import com.cinema.auth_identity.common.infrastructure.annotation.PersistenceAdapter;
import com.cinema.auth_identity.role.infrastructure.output.persistence.entity.RoleDBEntity;
import com.cinema.auth_identity.role.infrastructure.output.persistence.repository.RoleDBRepository;
import com.cinema.auth_identity.user.application.ports.output.persistence.FindingUserByEmailOutputPort;
import com.cinema.auth_identity.user.application.ports.output.persistence.StoringUserOutputPort;
import com.cinema.auth_identity.user.domain.model.UserEntityDomain;
import com.cinema.auth_identity.user.infrastructure.outputadapter.persistence.entity.UserDBEntity;
import com.cinema.auth_identity.user.infrastructure.outputadapter.persistence.mapper.UserMapper;
import com.cinema.auth_identity.user.infrastructure.outputadapter.persistence.repository.UserDBRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@PersistenceAdapter
@RequiredArgsConstructor
public class UserRepositoryOutputAdapter implements FindingUserByEmailOutputPort, StoringUserOutputPort {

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
}
