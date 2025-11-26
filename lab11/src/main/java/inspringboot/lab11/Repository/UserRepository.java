package inspringboot.lab11.Repository;

import inspringboot.lab11.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<User, Integer> {

    User findUserById(Integer id);

    User findUserByEmail(String email);

    User findUserByUserName(String userName);

    @Query("select u from User u where u.email = ?1 and u.password = ?2")
    User checkLogin(String email, String password);


}
