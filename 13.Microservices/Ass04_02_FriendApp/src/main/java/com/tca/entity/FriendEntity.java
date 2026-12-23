package com.tca.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="Friend")
public class FriendEntity {

	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Id	
	private Integer id;
	private String phoneNumber;
	private String friendNumber;
	private String friendName;
}
