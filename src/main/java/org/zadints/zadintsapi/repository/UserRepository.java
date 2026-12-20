package org.zadints.zadintsapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.zadints.zadintsapi.entity.account.UserEntity;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity,UUID> {}
