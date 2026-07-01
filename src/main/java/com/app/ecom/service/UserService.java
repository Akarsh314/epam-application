package com.app.ecom.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.app.ecom.dto.AddressDto;
import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.model.Address;
import com.app.ecom.model.User;
import com.app.ecom.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	public final UserRepository userRepository;
	private List<User> userList = new ArrayList<>();
//	private Long id = 1L;
	
	

//	public List<User> fetchAllUsers(){
	public List<UserResponse> fetchAllUsers(){
//		return userList;
//		userRepository.?
		List<User> userList = userRepository.findAll();
		return userList.stream()
				.map(this::mapToUserResponse)
				.collect(Collectors.toList());
	}
	
	private UserResponse mapToUserResponse(User user) {
		UserResponse response = new UserResponse();
		response.setId(user.getId());
		response.setFirstName(user.getFirstName());
		response.setLastName(user.getLastName());
		response.setEmail(user.getEmail());
		response.setPhone(user.getPhone());
		response.setUserRole(user.getUserRole());
		
		if(user.getAddress()!=null) {
			addressToAddressDto(user, response);
		}
		
		return response ;
	}
	private void addressToAddressDto(User user, UserResponse response) {
		Address address = user.getAddress();
		AddressDto addressDto = new AddressDto();
		addressDto.setStreet(address.getStreet());
		addressDto.setCity(address.getCity());
		addressDto.setState(address.getState());
		addressDto.setCountry(address.getCountry());
		addressDto.setZipcode(address.getZipcode());
		response.setAddressDto(addressDto);
	}
	
//	public List<User> addUsers(User user){
	public List<UserResponse> addUsers(UserRequest userRequest){
//		user.setId(id++);
//		userList.add(user);
//		return userList;
//		userRepository.save(user);
		
		User user  = new User();
		updateUserFromRequest(user, userRequest);
		userRepository.save(user);
		return userRepository.findAll()
				.stream()
				.map(this::mapToUserResponse)
				.toList();
	}
	
    private void updateUserFromRequest(User user, UserRequest userRequest) {
		// TODO Auto-generated method stub
		user.setFirstName(userRequest.getFirstName());
		user.setLastName(userRequest.getLastName());
		user.setEmail(userRequest.getEmail());
		user.setPhone(userRequest.getPhone());
//		user.setUserRole(UserRole.CUSTOMER);
		if(userRequest.getAddressDto()!=null) {
			addressDtoToAddress(user, userRequest);
		}
		
	}
    private void addressDtoToAddress(User user, UserRequest userRequest) {
		AddressDto addressDto = userRequest.getAddressDto();
		Address address = new Address();
		address.setCity(addressDto.getCity());
		address.setCountry(addressDto.getCountry());
		address.setState(addressDto.getState());
		address.setStreet(addressDto.getStreet());
		address.setZipcode(addressDto.getZipcode());
		user.setAddress(address);
    }

	//	public User updateFields(User user, ) {
//		if()
//	}
//	public boolean updateUser(Long id, User user) {
	public boolean updateUser(Long id, UserRequest userRequest) {
//		user.getId(id);
//		return userList.stream()
//			.filter(u -> u.getId().equals(id))
//			.findFirst()
//			.map((x) ->{
//				x.setFirstName(user.getFirstName());
//				x.setLastName(user.getLastName());
//				return true;
//			})
//			.orElseGet(() -> false);

//		return userRepository.findById(id)
//				.map(x -> {
//					if(user.getFirstName()!=null) {
//						x.setFirstName(user.getFirstName());
//					}
//					if(user.getLastName()!=null){
//						x.setLastName(user.getLastName());
//					}
////					if(user.getAddressId()!=null) {
////						x.setAddressId(user.getAddress())
////					}
//					x.setAddress(user.getAddress());
//
//					userRepository.save(x);
//					return true;
//				}).orElse(false);
//		User user = new User();
//		updateUserFromRequest(user, userRequest);
		return userRepository.findById(id)
				.map(x -> {
					updateUserFromRequest(x, userRequest);
//					if(user.getFirstName()!=null) {
//						x.setFirstName(user.getFirstName());
//					}
//					if(user.getLastName()!=null){
//						x.setLastName(user.getLastName());
//					}
////					if(user.getAddressId()!=null) {
////						x.setAddressId(user.getAddress())
////					}
////					Address address = new Address();
//					
//					x.setAddress(user.getAddress());

					userRepository.save(x);
					return true;
				}).orElse(false);
	}
//	public Optional<User> fetchUser(Long id){
	public Optional<UserResponse> fetchUser(Long id){

	//		for(User user: userList) {
//			if(user.getId() == id) {
//				return user;
//			}
//		}
//		return null;
		
//		return userList.stream()
//			.filter(user -> user.getId().equals(id))
//			.findFirst();
		return userRepository.findById(id)
				.map(this::mapToUserResponse);
	}
}
