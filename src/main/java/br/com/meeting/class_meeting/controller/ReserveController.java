package br.com.meeting.class_meeting.controller;

import br.com.meeting.class_meeting.dto.CreateReserveRequestDto;
import br.com.meeting.class_meeting.model.Reserve;
import br.com.meeting.class_meeting.service.ReserveService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/reserve")
@RequiredArgsConstructor
public class ReserveController {

	private final ReserveService reserveService;

	@PostMapping
	public ResponseEntity<Reserve> create(@RequestBody CreateReserveRequestDto request) {
		return ResponseEntity.status(201).body(reserveService.create(request));
	}

	@GetMapping
	public ResponseEntity<Page<Reserve>> list(@RequestParam(defaultValue = "0") int page,
											  @RequestParam(defaultValue = "10") int size) {
		return ResponseEntity.ok(reserveService.list(page, size));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> cancel(@PathVariable UUID id) {
		reserveService.cancel(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/by-room/{roomId}")
	public ResponseEntity<List<Reserve>> listByRoom(@PathVariable UUID roomId) {
		return ResponseEntity.ok(reserveService.listByRoom(roomId));
	}
}
