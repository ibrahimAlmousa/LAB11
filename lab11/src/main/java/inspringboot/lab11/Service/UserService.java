package inspringboot.lab11.Service;

import inspringboot.lab11.Model.User;
import inspringboot.lab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        user.setRegistrationDate(LocalDate.now());
        userRepository.save(user);
    }

    public Boolean updateUser(Integer id , User user){
        User oldUser = userRepository.findUserById(id);
        if(oldUser == null)
            return false;

        oldUser.setEmail(user.getEmail());
        oldUser.setPassword(user.getPassword());
        oldUser.setUserName(user.getUserName());
        userRepository.save(oldUser);
        return true;
    }

    public Boolean deleteUser(Integer id){
        User user = userRepository.findUserById(id);
        if(user == null)
            return false;

        userRepository.delete(user);
        return true;
    }

    public Boolean checkEmailAndPassword(String email, String password) {
        return userRepository.checkLogin(email, password) != null;
    }

    public User getByEmail(String email){
        return userRepository.findUserByEmail(email);
    }

    public User getByUserName(String userName){
        return userRepository.findUserByUserName(userName);
    }



}
