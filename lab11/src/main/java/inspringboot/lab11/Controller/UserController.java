package inspringboot.lab11.Controller;

import inspringboot.lab11.ApiResponse.ApiResponse;
import inspringboot.lab11.Model.User;
import inspringboot.lab11.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers() {
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id,
                                        @RequestBody @Valid User user,
                                        Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        if (userService.updateUser(id, user))
            return ResponseEntity.status(200).body(new ApiResponse("update successfully"));

        return ResponseEntity.status(400).body(new ApiResponse("user not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        if (userService.deleteUser(id))
            return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));

        return ResponseEntity.status(400).body(new ApiResponse("user not found"));
    }

    @GetMapping("/check/{email}/{password}")
    public ResponseEntity<?> check(@PathVariable String email, @PathVariable String password) {
        if (userService.checkEmailAndPassword(email, password))
            return ResponseEntity.status(200).body(new ApiResponse("valid"));

        return ResponseEntity.status(400).body(new ApiResponse("invalid"));
    }

    @GetMapping("/get-by-email/{email}")
    public ResponseEntity<?> getByEmail(@PathVariable String email){
        return ResponseEntity.status(200).body(userService.getByEmail(email));
    }

    @GetMapping("/get-by-user-name/{userName}")
    public ResponseEntity<?> getByUserName(@PathVariable String userName){
        return ResponseEntity.status(200).body(userService.getByUserName(userName));
    }


}
