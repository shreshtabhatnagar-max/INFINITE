package infinit.example.INFINITE.Service;

import infinit.example.INFINITE.Dto.AuthResponseDto;
import infinit.example.INFINITE.Dto.LoginDto;
import infinit.example.INFINITE.Dto.UserRequestDto;
import infinit.example.INFINITE.Mapper.UserMapper;
import infinit.example.INFINITE.Model.User;
import infinit.example.INFINITE.Repository.UserRepository;
import infinit.example.INFINITE.Security.JwtUtil;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    //  private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    public void testMethod() {
        log.info("User");
    }


    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public User updateUser(Long id, UserRequestDto dto) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User Not Found "));

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setLastName(dto.getLastName());
        user.setEducation(dto.getEducation());
        user.setMobileNo(dto.getMobileNo());
        user.setHobbies(dto.getHobbies());
        user.setDob(dto.getDob());
        user.setAim(dto.getAim());
        user.setAge(dto.getAge());
        return userRepository.save(user);
    }

    public AuthResponseDto login(LoginDto dto) {
        User user = userRepository.findByEmail(dto.getEmail());

        if (user == null) {
            return new AuthResponseDto(null, "User not found");
        }

        if (user.getPassword().equals(dto.getPassword())) {
            String token = jwtUtil.generateToken(user.getEmail());
            return new AuthResponseDto(token, "Login successful");
        }

        return new AuthResponseDto(null, "Invalid password");
    }

    public String registerUser(UserRequestDto userRequestDto) {
        User user = new User();
        log.info("DTO Data:{}", userRequestDto);
        log.info("This is our data ");
        //log.warn("Invalid Syntax");
        //System.out.println(userRequestDto);
        user.setName(userRequestDto.getName());
        user.setEmail(userRequestDto.getEmail());
        user.setPassword(userRequestDto.getPassword());
        user.setLastName(userRequestDto.getLastName());
        user.setEducation(userRequestDto.getEducation());
        user.setMobileNo(userRequestDto.getMobileNo());
        user.setHobbies(userRequestDto.getHobbies());
        user.setDob(userRequestDto.getDob());
        user.setAim(userRequestDto.getAim());
        user.setAge(userRequestDto.getAge());
        userRepository.save(user);
        return "User Register Sucessfully";
    }

    public void deleteNullEducationUsers() {
        userRepository.deleteUserWithNullEducation();
    }

    public User createUser(UserRequestDto dto) {
        System.out.println("API HIT");

        User existingUser = userRepository.findByEmail(dto.getEmail());
        if (existingUser != null) {
            throw new RuntimeException("Email already exists");
        }
        User user = UserMapper.toEntity(dto);


        return userRepository.save(user);
    }
}
