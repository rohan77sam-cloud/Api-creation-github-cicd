package com.tyss.ibm.apicreation_github_cicd.repository;


import com.tyss.ibm.apicreation_github_cicd.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByBalance(Double balance);
}
