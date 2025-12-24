package com.example.crud.dto;

import java.util.List;

import com.example.crud.Entity.Note;
import com.example.crud.service.enums.DealStage;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DealResponseDto {
	private String id;
	private String clientName;
	private String dealType;
	private String sector;

	private Long dealValue;

	private DealStage  currentStage;
	private String summary;

	private List<Note> notes;

}
