package infinit.example.INFINITE.Repository;

import infinit.example.INFINITE.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);
}