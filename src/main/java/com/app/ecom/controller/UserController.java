package com.app.ecom.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
//	@Autowired
	private final UserService userService;
//	private Object user;
	

//	public UserController(UserService userService) {
//		super();
//		this.userService = userService;
//	}
	@GetMapping
//	@GetMapping("/api/users")
//	@RequestMapping(value = "/api/users", method=RequestMethod.GET)
//	public ResponseEntity<List<User>> getAllUsers(){
	public ResponseEntity<List<UserResponse>> getAllUsers(){
//		return new ResponseEntity<>(userService.fetchAllUsers(), HttpStatus.OK);
		return ResponseEntity.ok(userService.fetchAllUsers());
//		return userService.fetchAllUsers();
	}

	@GetMapping("/{id}")
//	@GetMapping("/api/users/{id}")
//	public ResponseEntity<User> getUser(@PathVariable Long id){
	public ResponseEntity<UserResponse> getUser(@PathVariable Long id){
//		Optional<User> user = userService.fetchUser(id);
//		if(user == null) {
//			return ResponseEntity.notFound().build();
//		}
//		return ResponseEntity.ok(user);

//		return userService.fetchUser(id)
//				.map(ResponseEntity::ok)
//				.orElseGet(() ->ResponseEntity.notFound().build());
		return userService.fetchUser(id)
				.map(ResponseEntity::ok)
				.orElseGet(() ->ResponseEntity.notFound().build());
	}
	@PostMapping
//	@PostMapping("/api/users")
//	public ResponseEntity<String> createUsers(@RequestBody User user){
	public ResponseEntity<String> createUsers(@RequestBody UserRequest userRequest){
//		userService.addUsers(user);
		userService.addUsers(userRequest);
		return ResponseEntity.ok("userList created");
	}

	@PutMapping("/{id}")
//	@PutMapping("/api/users/{id}")
//	public ResponseEntity<String> updateUsers(@PathVariable Long id, @RequestBody User user){
//		boolean isUpdated = userService.updateUser(id , user);
	public ResponseEntity<String> updateUsers(@PathVariable Long id, @RequestBody UserRequest updateUserRequest){
		boolean isUpdated = userService.updateUser(id , updateUserRequest);
		return isUpdated ? ResponseEntity.ok("user with id " + id + " updated") : ResponseEntity.unprocessableContent().body("Unsuccessful! Please verify the content " + updateUserRequest.toString());
	}
}
