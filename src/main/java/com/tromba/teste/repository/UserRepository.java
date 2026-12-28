package com.tromba.teste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tromba.teste.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
