package com.example.UserService.UserService;


import com.example.UserService.DTO.UserDto;
import com.example.UserService.PollFeignClient.PollAnswerClient;
import com.example.UserService.exceptions.UserAlreadyExistsException;
import com.example.UserService.exceptions.UserNotFoundExciption;
import com.example.UserService.model.User;
import com.example.UserService.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;




@Service
public class UserService {

	@Autowired
	UserRepository userRepository;
	@Autowired
	PollAnswerClient pollService;


	@Transactional
	public User createUser(UserDto userDto) {
		if (userRepository.getUserByEmail ( userDto.getEmail () ) != null) {
			throw new UserAlreadyExistsException ( "user already exists with email: " + userDto.getEmail () );
		}

		User newUser = new User ();
		newUser.setFirstName ( userDto.getFirstName () );
		newUser.setLastName ( userDto.getLastName () );
		newUser.setEmail ( userDto.getEmail () );
		newUser.setAge ( userDto.getAge () );
		newUser.setAddress ( userDto.getAddress () );


		return userRepository.save ( newUser );
	}

	@Transactional
	public User updateUser(Long id, UserDto userDto) {
		User existingUser = userRepository.findById ( id ).orElseThrow ( () -> new UserNotFoundExciption ( "User with ID:" + id + " not found" ) );

		existingUser.setFirstName ( userDto.getFirstName () );
		existingUser.setLastName ( userDto.getLastName () );
		existingUser.setEmail ( userDto.getEmail () );
		existingUser.setAge ( userDto.getAge () );
		existingUser.setAddress ( userDto.getAddress () );
		return userRepository.save ( existingUser );
	}


	@Transactional
	public void deleteUserById(Long userid) {
		User user = userRepository.getById ( userid );

		if (!userRepository.existsById ( userid )) {
			throw new UserNotFoundExciption ( "User with ID:" + userid + " not found" );
		}
		try {
			pollService.deleteAllAnswersByUserId ( userid );

		}catch (Exception e) {
			System.err.println ( "CRITICAL: Failed to delete user answers for user ID " + userid + ". Error: " + e.getMessage () );

		}
		 userRepository.deleteById ( userid );
	}

	public User getUserById(Long userid) {
		return userRepository.findById ( userid )
				.orElseThrow ( () -> new UserNotFoundExciption ( "User with ID:" + userid + " not found" ) );
	}
	public boolean isUserRegistered(Long userId) {
		return userRepository.existsById ( userId );
	}


}






