package org.example.itkspringmvc.repository;

import org.example.itkspringmvc.model.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

public interface UserRepository extends JpaRepository<Users, Long> {

    Page<Users> findAll(Pageable pageable);
}
