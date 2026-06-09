package com.himpapawid.ticketingsystem.user;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    //CREATE
    public UserDTO createUser(User user){
        User userToSave = userRepository.save(user);
        return userMapper.toDTO(userToSave);
    }

    //READ
    public List<UserDTO> getUsers(){
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDTO)
                .toList();
    }

    //READ
    public List<UserDTO> getSelectedRole(){
        return userRepository.findAll()
                .stream()
                .filter(user -> user.getFirstName().contains("Luciano") || user.getLastName().contains("Black"))
                .map(userMapper::toDTO)
                .toList();
    }

    //UPDATE
    public User updateUser(int userId, User user){
        User userToUpdate = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getFirstName() != null && !user.getFirstName().isEmpty()){
            userToUpdate.setFirstName(user.getFirstName());
        }
        if (user.getMiddleName() != null && !user.getMiddleName().isEmpty()){
            userToUpdate.setMiddleName(user.getMiddleName());
        }
        if (user.getLastName() != null && !user.getLastName().isEmpty()){
            userToUpdate.setLastName(user.getLastName());
        }
        if (user.getAddress() != null && !user.getAddress().isEmpty()){
            userToUpdate.setAddress(user.getAddress());
        }
        if (user.getBirthDate() != null){
            userToUpdate.setBirthDate(user.getBirthDate());
        }

        return userRepository.save(userToUpdate);
    }

    //DELETE
    public void deleteUser(int userId){
        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(userId);
    }
}
