package com.example.taskmanager.service;

import com.example.taskmanager.dto.UserCreateDto;
import com.example.taskmanager.dto.UserResponseDto;
import com.example.taskmanager.dto.UserUpdateDto;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.entity.Users;
import com.example.taskmanager.enums.Role;
import com.example.taskmanager.exception.DuplicateUser;
import com.example.taskmanager.exception.UserNotFoundException;
import com.example.taskmanager.mapper.UserMapper;
import com.example.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    @Override
    public UserResponseDto createUser(UserCreateDto userCreateDto) {

      if(userRepository.findByName(userCreateDto.getName()).isPresent()){
          throw  new DuplicateUser("user having"+ userCreateDto.getName()+"is present");
      }
        Users user= UserMapper.toEntity(userCreateDto);

        return UserMapper.toDto(userRepository.save(user));
    }

    @Override
    public UserResponseDto getById(Long id) {
        Users user=userRepository.findById(id)
                .orElseThrow(()->new UserNotFoundException("user with name "+ id +"is not found"));
        return UserMapper.toDto(user);
    }

    @Override
    public Page<UserResponseDto> getAllUser(
            String name,
            String email,
            Role role,

            Pageable pageable
    ) {
        return  userRepository.searchUSER(name,email,role ,pageable)
                .map(UserMapper::toDto);


                //userRepository.findAll()
               // .stream()
                ////.map(UserMapper::toDto)
               // .toList();

    }

    @Override
    public UserResponseDto updateUser(Long id, UserCreateDto dto) {
     Users  user=userRepository.findById(id)
             .orElseThrow(()->new RuntimeException("user not found"));

     user.setName(dto.getName());
     user.setEmail(dto.getEmail());
     user.setRole(dto.getRole());
     user.setCreatedAt(dto.getCreatedAt());

     return UserMapper.toDto(userRepository.save(user));
    }

    @Override
    public void deleteUser(Long id) {
        if(!userRepository.existsById(id))
            throw new RuntimeException("user not found");
        userRepository.deleteById(id);
    }

    @Override
    public UserResponseDto partialUpadte(Long id, UserUpdateDto dto) {
        Users user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("user not found"));

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

         UserMapper.updateEntity(user,dto);
        return UserMapper.toDto(userRepository.save(user));


    }
    }

