package com.forohub.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.forohub.domain.user.User;
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
}
