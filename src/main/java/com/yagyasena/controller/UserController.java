package com.yagyasena.controller;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yagyasena.DTO.CreateUserRequestDto;
import com.yagyasena.DTO.ResponseUserDTO;
import com.yagyasena.DTO.UpdateUserRequestDTO;
import com.yagyasena.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

  private UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @PostMapping
  public ResponseEntity<ResponseUserDTO> saveUser(@Valid @RequestBody CreateUserRequestDto ceateUserReq) {
    ResponseUserDTO object = userService.saveUser(ceateUserReq);

    return ResponseEntity.status(HttpStatus.CREATED).body(object);

  }

  @GetMapping("/{id}")
  public ResponseEntity<ResponseUserDTO> getUserData(@PathVariable UUID id) {
    ResponseUserDTO useropt = userService.getUser(id);

    return ResponseEntity.status(HttpStatus.OK).body(useropt);
  }

  @GetMapping
  public ResponseEntity<List<ResponseUserDTO>> getAllUser() {
    List<ResponseUserDTO> object = userService.getAllUser();
    return ResponseEntity.status(HttpStatus.OK).body(object);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
    userService.deleteUserById(id);
    return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

  }

  @PutMapping("/{id}")
  public ResponseEntity<ResponseUserDTO> updateUser(@PathVariable UUID id,
      @Valid @RequestBody UpdateUserRequestDTO user) {
    ResponseUserDTO object = userService.updateUser(user, id);
    return ResponseEntity.status(HttpStatus.OK).body(object);
  }

}
