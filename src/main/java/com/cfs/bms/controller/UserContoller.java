package com.cfs.bms.controller;

import com.cfs.bms.dto.UserDto;
import com.cfs.bms.model.User;
import com.cfs.bms.repository.UserRepository;
import com.cfs.bms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "")
public class UserContoller {

    private final UserService userService;

    public UserContoller(UserService userService)
    {
        this.userService=userService;
    }

    @PostMapping
     public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto)
     {
         UserDto create = userService.createUser(userDto);
         return ResponseEntity.ok(userDto);
     }

     @GetMapping("/{id}")
     public ResponseEntity<UserDto> getUserById(@PathVariable Long id)
     {
         UserDto userDto = userService.getUserById(id);
         return ResponseEntity.ok(userDto);
     }

     @PutMapping("/{id}")
     public ResponseEntity<UserDto> updateUser(@PathVariable Long id , @RequestBody UserDto userDto)
     {
         UserDto update = userService.updateUser(id,userDto);
         return ResponseEntity.ok(update);
     }

     @DeleteMapping("/{id}")
     public void deleteUser(@PathVariable Long id)
     {
         userService.deleteUser(id);
     }
}
