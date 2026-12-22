package com.tca.service;

import java.util.List;

import com.tca.entity.FriendEntity;

public interface FriendService {

	public FriendEntity addFriend(FriendEntity friendEntity);
	public List<Object[]> fetchedAllFriend(String phoneNumber);
}
