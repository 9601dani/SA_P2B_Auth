package com.cinema.auth_identity.role.infrastructure.output.persistence.repository;

import com.cinema.auth_identity.role.infrastructure.output.persistence.entity.RoleDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface RoleDBRepository extends JpaRepository<RoleDBEntity, Long> {

     Optional<RoleDBEntity> findByName(String name);

    List<RoleDBEntity> findAllByNameNot(String name);

}
