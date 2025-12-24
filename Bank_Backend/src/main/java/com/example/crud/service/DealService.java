package com.example.crud.service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.crud.Entity.Deal;
import com.example.crud.Entity.Note;
import com.example.crud.exception.ResourceNotFoundException;
import com.example.crud.repo.DealRepository;
import com.example.crud.service.enums.DealStage;

@Service
public class DealService {
	
	private final DealRepository dealRepository;

    public DealService(DealRepository dealRepository) {
        this.dealRepository = dealRepository;
    }

    public Deal createDeal(Deal deal, String userId) {
        deal.setCreatedBy(userId);
        if (deal.getDealValue() == null) deal.setDealValue(0L);
        if (deal.getNotes() == null) deal.setNotes(new ArrayList<>());
        deal.setCreatedAt(Instant.now());
        deal.setUpdatedAt(Instant.now());
        return dealRepository.save(deal);
    }



    // 2. Get all deals
    public List<Deal> getAllDeals() {
        return dealRepository.findAll();
    }

    // 3. Get deal by ID
    public Deal getDealById(String id) {
        return dealRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Deal not found with id: " + id));
    }

    // 4. Update basic fields
    public Deal updateBasicFields(String id, Deal updatedDeal) {
        Deal deal = getDealById(id);

        deal.setSummary(updatedDeal.getSummary());
        deal.setSector(updatedDeal.getSector());
        deal.setDealType(updatedDeal.getDealType());
        deal.setUpdatedAt(Instant.now());

        return dealRepository.save(deal);
    }

    // 5. Update stage
    public Deal updateStage(String id, DealStage stage) {
        Deal deal = getDealById(id);

        deal.setCurrentStage(stage);
        deal.setUpdatedAt(Instant.now());

        return dealRepository.save(deal);
    }

    // 6. Update deal value (ADMIN only)
    public Deal updateDealValue(String id, Long value) {
        Deal deal = getDealById(id);

        deal.setDealValue(value);
        deal.setUpdatedAt(Instant.now());

        return dealRepository.save(deal);
    }

    // 7. Add note
    public Deal addNote(String id, String userId, String noteText) {
        Deal deal = getDealById(id);
        
        if (deal.getNotes() == null) {
            deal.setNotes(new ArrayList<>());
        }


        deal.getNotes().add(
            new Note(userId, noteText, Instant.now())
        );

        deal.setUpdatedAt(Instant.now());
        return dealRepository.save(deal);
    }

    // 8. Delete deal (ADMIN only)
    public String deleteDeal(String id) {
    	Deal deal = getDealById(id); // ensures existence
        dealRepository.delete(deal);
        return "deleted Successfully";
    }


}
