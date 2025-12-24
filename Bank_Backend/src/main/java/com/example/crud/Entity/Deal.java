package com.example.crud.Entity;

import java.time.Instant;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.example.crud.service.enums.DealStage;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "deals")
public class Deal {
	@Id
	private String id;
    private String clientName;
    private String dealType;
    private String sector;
    private Long dealValue; 
    @JsonProperty("stage")   // 👈 map frontend "stage" to backend
    private DealStage currentStage;
    

    
    private String summary;
    private List<Note> notes;
    private String createdBy;
    private Instant createdAt;
    private Instant updatedAt;

    

}