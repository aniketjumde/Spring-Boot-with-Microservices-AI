package com.tca.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tca.entity.FriendEntity;

public interface FriendRepository extends JpaRepository<FriendEntity, Integer> {

	
	@Query("SELECT COUNT(f) FROM FriendEntity f WHERE f.phoneNumber = :phoneNumber AND f.friendNumber = :friendNumber")
	public int checkFriendContact(@Param("phoneNumber") String phoneNumber,
								  @Param("friendNumber") String friendNumber
								);
	
	@Query("SELECT f.friendNumber,f.friendName FROM FriendEntity f WHERE f.phoneNumber = :phoneNumber")
	public List<Object[]> fetchedFriendContacts(@Param("phoneNumber") String phoneNumber);
}
