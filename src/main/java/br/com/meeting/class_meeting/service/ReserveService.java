package br.com.meeting.class_meeting.service;

import br.com.meeting.class_meeting.dto.CreateReserveRequestDto;
import br.com.meeting.class_meeting.exceptions.NotFoundException;
import br.com.meeting.class_meeting.model.Reserve;
import br.com.meeting.class_meeting.model.Room;
import br.com.meeting.class_meeting.repository.ReserveRepository;
import br.com.meeting.class_meeting.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReserveService {

    private final ReserveRepository reserveRepository;
    private final RoomRepository roomRepository;

    public Reserve create(CreateReserveRequestDto dto) {
        Room room = roomRepository.findById(dto.getRoomId()).orElseThrow(() -> new NotFoundException("Room not found"));

        if (dto.getStartDate() == null || dto.getFinalDate() == null || !dto.getStartDate().isBefore(dto.getFinalDate())) {
            throw new IllegalArgumentException("Invalid date interval");
        }

        List<Reserve> conflicts = reserveRepository.findConflicting(dto.getRoomId(), dto.getStartDate(), dto.getFinalDate());
        if (!conflicts.isEmpty()) {
            throw new IllegalArgumentException("Conflicting reservation");
        }

        Reserve r = new Reserve();
        r.setId(UUID.randomUUID());
        r.setRoom(room);
        r.setStartDate(dto.getStartDate());
        r.setFinalDate(dto.getFinalDate());
        r.setReserveBy(dto.getReserveBy());
        return reserveRepository.save(r);
    }

    public Page<Reserve> list(int page, int size) {
        Pageable p = PageRequest.of(page, size);
        return reserveRepository.findAll(p);
    }

    public void cancel(UUID id) {
        Reserve r = reserveRepository.findById(id).orElseThrow(() -> new NotFoundException("Reserve not found"));
        reserveRepository.delete(r);
    }

    public List<Reserve> listByRoom(UUID roomId) {
        return reserveRepository.findByRoom_Id(roomId);
    }
}

