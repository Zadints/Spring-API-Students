package org.zadints.zadintsapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.zadints.zadintsapi.entity.account.RoleEntity;
import org.zadints.zadintsapi.entity.account.UserEntity;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
    public Optional<RoleEntity> findRoleEntityByName(String name);
}
