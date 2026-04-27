package br.com.meeting.class_meeting.service;

import br.com.meeting.class_meeting.dto.CreateRoomRequestDto;
import br.com.meeting.class_meeting.exceptions.NotFoundException;
import br.com.meeting.class_meeting.model.Room;
import br.com.meeting.class_meeting.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoomService {

	private final RoomRepository repository;

	@CacheEvict(value = "rooms", allEntries = true)
	public Room create(CreateRoomRequestDto dto) {
		Room r = new Room();
		r.setId(java.util.UUID.randomUUID());
		r.setName(dto.getName());
		r.setCapacity(dto.getCapacity());
		r.setLocation(dto.getLocation());
		return repository.save(r);
	}

	@Cacheable("rooms")
	public Page<Room> list(int page, int size) {
		Pageable p = PageRequest.of(page, size);
		return repository.findAll(p);
	}

	public Room getById(UUID id) {
		return repository.findById(id).orElseThrow(() -> new NotFoundException("Room not found"));
	}

	@CacheEvict(value = "rooms", allEntries = true)
	public Room update(UUID id, CreateRoomRequestDto dto) {
		Room existing = getById(id);
		existing.setName(dto.getName());
		existing.setCapacity(dto.getCapacity());
		existing.setLocation(dto.getLocation());
		return repository.save(existing);
	}

	@CacheEvict(value = "rooms", allEntries = true)
	public void delete(UUID id) {
		Room existing = getById(id);
		repository.delete(existing);
	}
}
