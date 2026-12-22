package org.zadints.zadintsapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.zadints.zadintsapi.entity.account.RoleEntity;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
}
