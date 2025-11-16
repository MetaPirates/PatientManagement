package com.example.AuthService.Repo;

import com.example.AuthService.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AuthRepo extends JpaRepository<User, UUID> {

    public User findByEmail(String email);
}
