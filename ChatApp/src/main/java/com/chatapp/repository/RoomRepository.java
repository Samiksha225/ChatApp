package com.chatapp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.chatapp.entity.Room;

public interface RoomRepository extends MongoRepository<Room, String>{
	
	Room findByRoomId(String roomId);
	

}
 