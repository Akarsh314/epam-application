package com.app.ecom.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity(name = "addresses")
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String street;
	private String city;
	private String state;
	private String country;
	private String zipcode;
	
	
}

/*
 * Insert into addresses (City, country, state, street, zipcode) values
 * ('Tokyo', 'Japan', 'Hiroshima', 'Watashi', 12121);
 */
