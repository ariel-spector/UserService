package com.example.UserService.ControllerUser;

import com.example.UserService.DTO.UserDto;
import com.example.UserService.DTO.UserValidationDTO;
import com.example.UserService.UserService.UserService;
import com.example.UserService.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping
	public ResponseEntity<User>createUser(@RequestBody UserDto userDto){
		User NewUser = userService.createUser ( userDto );
		return new ResponseEntity<> ( NewUser, HttpStatus.CREATED);
	}
	@PutMapping("/{id}")
	public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody UserDto userDto){
		User updatedUser = userService.updateUser ( id, userDto );
		return new ResponseEntity<> ( updatedUser, HttpStatus.OK );
	}

	@GetMapping("/{id}")
	public ResponseEntity<User> getUserById(@PathVariable Long id) {
		User user = userService.getUserById ( id );
		return new ResponseEntity<> ( user, HttpStatus.OK );
	}

    @DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
		userService.deleteUserById ( id );
		return ResponseEntity.noContent ().build ();
	}
	@GetMapping("/{id}/validate")
	public ResponseEntity<UserValidationDTO> validateUserExists(@PathVariable Long id){
		boolean exists = userService.isUserRegistered ( id );
		if (exists){
			return  ResponseEntity.ok (new UserValidationDTO (id,true) );
		}else {
			return ResponseEntity.notFound ().build ();
		}
	}

}
