package ecommerce.controllers;

import ecommerce.data.models.User;
import ecommerce.dto.UserRequestDTO;
import ecommerce.dto.UserResponseDTO;
import ecommerce.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.StreamingHttpOutputMessage;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // GET ALL USERS
    @GetMapping

    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        List<UserResponseDTO> userResponseDTO = userService.users();
        return ResponseEntity.ok(userResponseDTO);
    }

    // CREATE USER
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody UserRequestDTO requestDTO) {
       UserResponseDTO userResponseDTO = userService.addUser(requestDTO);
       return  ResponseEntity.status(HttpStatus.CREATED).body(userResponseDTO);


        // return userService.addUser(requestDTO);
    }

    // GET USER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUser(@PathVariable Long id) {
        UserResponseDTO responseDTO = userService.findById(id);
        return  ResponseEntity.ok(responseDTO);
    }

    // UPDATE USER
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO>  updateUser(
            @PathVariable Long id,
            @RequestBody UserRequestDTO requestDTO) {
        UserResponseDTO user = userService.updateUser(id, requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}
