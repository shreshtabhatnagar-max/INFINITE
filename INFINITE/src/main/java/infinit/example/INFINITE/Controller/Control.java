package infinit.example.INFINITE.Controller;

import infinit.example.INFINITE.Dto.AuthResponseDto;
import infinit.example.INFINITE.Dto.LoginDto;
import infinit.example.INFINITE.Dto.UserRequestDto;
import infinit.example.INFINITE.Model.User;
import infinit.example.INFINITE.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class Control {

    @Autowired
    private UserService userService;

    @GetMapping("/test")
    public String test() {
        userService.testMethod();
        return "Method Execute";
    }

    @PostMapping("/user")
    public User createUser(@RequestBody UserRequestDto dto) {
        return userService.createUser(dto);
    }

    @PostMapping("/req/user")
    public String registerUser(@RequestBody UserRequestDto dto) {
        return userService.registerUser(dto);
    }

    @PostMapping("/login")
    public AuthResponseDto login(@RequestBody LoginDto dto) {
        return userService.login(dto);
    }

    @PutMapping("/user/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody UserRequestDto dto) {
        return userService.updateUser(id, dto);
    }

    @DeleteMapping("/delete-null-education")
    public String deleteNullEducation() {
        userService.deleteNullEducationUsers();
        return "Deleted User Where Education Is Null";
    }
}





