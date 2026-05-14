package infinit.example.INFINITE.Repository;

import infinit.example.INFINITE.Model.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;


public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);
    @Modifying
    @Transactional
    @Query("DELETE FROM User u WHERE u.education IS NULL")
    void deleteUserWithNullEducation();

}