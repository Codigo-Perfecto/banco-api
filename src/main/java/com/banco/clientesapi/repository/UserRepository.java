package com.banco.clientesapi.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.banco.clientesapi.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
}
