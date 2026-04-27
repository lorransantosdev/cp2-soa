package br.com.meeting.class_meeting.repository;

import br.com.meeting.class_meeting.model.Reserve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface ReserveRepository extends JpaRepository<Reserve, UUID> {

	@Query("select r from Reserve r where r.room.id = :roomId and (r.startDate < :finalDate and r.finalDate > :startDate)")
	List<Reserve> findConflicting(@Param("roomId") UUID roomId, @Param("startDate") LocalDateTime startDate, @Param("finalDate") LocalDateTime finalDate);

	List<Reserve> findByRoom_Id(UUID roomId);
}
