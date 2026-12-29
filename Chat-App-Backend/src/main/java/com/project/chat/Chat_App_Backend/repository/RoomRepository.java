package com.project.chat.Chat_App_Backend.repository;

import com.project.chat.Chat_App_Backend.entities.Room;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RoomRepository extends MongoRepository<Room,String> {
    Room findByRoomId(String roomId);
}
