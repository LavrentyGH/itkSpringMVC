package org.example.itkspringmvc.repository;

import org.example.itkspringmvc.model.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Page<UserEntity> findAll(Pageable pageable);
    @Query("select u from UserEntity u where u.name = :userName")
    Optional<UserEntity> findByUserName(@Param("userName") String userName);

    @Modifying
    @Transactional
    @Query("UPDATE UserEntity  u SET u.failedAttempts = :failedAttempts WHERE u.name = :userNAme")
    void updateFailedAttempts(@Param("failedAttempts") int failedAttempts, @Param("userNAme") String userName);

    @Modifying
    @Query("UPDATE UserEntity u set u.isAccountNonLocked = :lock, u.failedAttempts = 0 WHERE u.name = :userName")
    void updateAccountLocker(@Param("Lock") boolean lock, @Param("userName") String userName);
}
