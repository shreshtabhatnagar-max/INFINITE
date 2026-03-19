package infinit.example.INFINITE.Mapper;

import infinit.example.INFINITE.Dto.UserRequestDto;
import infinit.example.INFINITE.Model.User;

public class UserMapper {

    public static User toEntity(UserRequestDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setAge(dto.getAge());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setLastName(dto.getLastName());
        user.setEducation(dto.getEducation());
        user.setMobileNo(dto.getMobileNo());

        return user;
    }
}
