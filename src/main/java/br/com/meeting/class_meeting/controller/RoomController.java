package br.com.meeting.class_meeting.controller;

import br.com.meeting.class_meeting.dto.CreateRoomRequestDto;
import br.com.meeting.class_meeting.model.Room;
import br.com.meeting.class_meeting.service.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/v1/room")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @PostMapping
    public ResponseEntity<Room> create(@RequestBody CreateRoomRequestDto request) {
        Room created = roomService.create(request);
        return new org.springframework.http.ResponseEntity<>(created, org.springframework.http.HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<Room>> list(@RequestParam(defaultValue = "0") int page,
                                           @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(roomService.list(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Room> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(roomService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Room> update(@PathVariable UUID id, @RequestBody CreateRoomRequestDto request) {
        return ResponseEntity.ok(roomService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        roomService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
