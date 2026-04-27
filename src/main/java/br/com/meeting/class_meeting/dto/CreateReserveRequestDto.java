package br.com.meeting.class_meeting.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateReserveRequestDto {
    private UUID roomId;
    private LocalDateTime startDate;
    private LocalDateTime finalDate;
    private String reserveBy;
}
