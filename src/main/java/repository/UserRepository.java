package at.ac.mdw.mydemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import at.ac.mdw.mydemo.domain.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // findAll() ist bereits von JpaRepository enthalten
    
}
