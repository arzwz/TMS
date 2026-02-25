package com.dansmultipro.TMS.controller;

import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.DeleteResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.auth.UpdatePasswordRequestDto;
import com.dansmultipro.TMS.dto.user.CreateUserRequestDto;
import com.dansmultipro.TMS.dto.user.UpdateUserRequestDto;
import com.dansmultipro.TMS.dto.user.UserResponseDto;
import com.dansmultipro.TMS.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getUsers() {
        List<UserResponseDto> responseDtos = userService.getAll();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable String id) {
        UserResponseDto responseDto = userService.getById(UUID.fromString(id));
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CreateResponseDto> registerUser(@RequestBody @Valid CreateUserRequestDto register) {
        CreateResponseDto responseDto = userService.create(register);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<UpdateResponseDto> updateUser(@PathVariable String id, @RequestBody @Valid UpdateUserRequestDto register) {
        UpdateResponseDto responseDto = userService.update(UUID.fromString(id), register);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @PatchMapping("/change-password")
    public ResponseEntity<UpdateResponseDto> updatePasswordUser(@RequestBody @Valid UpdatePasswordRequestDto requestDto) {
        UpdateResponseDto responseDto = userService.changePassword(requestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteResponseDto> deleteUser(@PathVariable String id) {
        DeleteResponseDto responseDto = userService.delete(UUID.fromString(id));
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }


}
