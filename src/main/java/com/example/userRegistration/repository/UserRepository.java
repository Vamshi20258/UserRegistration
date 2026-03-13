package com.example.userRegistration.repository;


import com.example.userRegistration.entity.User;
import com.example.userRegistration.entity.enums.UserType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByEmail(String email);
    Optional<User> findByPhone(String phone);

    List<User> findByUserType(UserType userType);

}
