package com.project.chat.Chat_App_Backend.controllers;

import com.project.chat.Chat_App_Backend.entities.Message;
import com.project.chat.Chat_App_Backend.entities.Room;
import com.project.chat.Chat_App_Backend.repository.RoomRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rooms")
@CrossOrigin("http://localhost:3000")
public class RoomController {

    private RoomRepository roomRepository;

    public RoomController(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    //create room
    @PostMapping("/create")
    public ResponseEntity<?> createRoom(@RequestBody String roomId) {

        Room existingRoom = roomRepository.findByRoomId(roomId);

        if (existingRoom != null) {
            return ResponseEntity.badRequest().body("Room Already Exist!");
        }

        Room room = new Room();
        room.setRoomId(roomId);

        Room savedRoom = roomRepository.save(room);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedRoom);
    }

    //get room : join
    @GetMapping("/{roomId}")
    public ResponseEntity<?> joinRoom(@PathVariable String roomId){
        Room room = roomRepository.findByRoomId(roomId);
        if(room == null){
            return ResponseEntity.badRequest().body("Room not Found");
        }
        return ResponseEntity.ok(room);
    }

    //get message of room
    @GetMapping("/{roomId}/messages")
    public ResponseEntity<List<Message>> getMessages(@PathVariable String roomId,
                                                     @RequestParam(value = "page", defaultValue = "0", required = false)
                                                     int page,
                                                     @RequestParam(value = "size", defaultValue = "20", required = false)
                                                     int size
                                                     ){

        Room room = roomRepository.findByRoomId(roomId);
        if(room == null)
            return ResponseEntity.badRequest().build();

        //get message
        //pagination
        List<Message> messages = room.getMessages();
        int start = Math.max(0, messages.size() - (page+1) * size);
        int end = Math.min(messages.size(), start+size);

        List<Message> paginatedMessage = messages.subList(start,end);

        return ResponseEntity.ok(paginatedMessage);
    }
}
