package com.tca.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tca.FriendAlreadyExitsException;
import com.tca.entity.FriendEntity;
import com.tca.exception.FriendNotFoundException;
import com.tca.repository.FriendRepository;

@Service("friendService")
public class FriendServiceImpl implements FriendService {
 
	@Autowired
	private FriendRepository friendRepository;

	@Override
	public FriendEntity addFriend(FriendEntity friendEntity) {

		if(friendRepository.checkFriendContact(friendEntity.getPhoneNumber(),friendEntity.getFriendNumber())==1)
		{
			throw new FriendAlreadyExitsException("Friend Alread Exits !!!");
		}
		else
		{
			return friendRepository.save(friendEntity);
		}
	}

	@Override
	public List<Object[]> fetchedAllFriend(String phoneNumber) {

	    List<Object[]> friendList =
	            friendRepository.fetchedFriendContacts(phoneNumber);

	    if (friendList == null || friendList.isEmpty()) {
	        throw new FriendNotFoundException(
	                "Friend Contacts Not Found for Phone Number: " + phoneNumber);
	    }

	    return friendList;
	}
	
}
