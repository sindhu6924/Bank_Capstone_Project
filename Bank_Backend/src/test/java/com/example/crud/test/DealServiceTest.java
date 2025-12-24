package com.example.crud.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.crud.Entity.Deal;
import com.example.crud.exception.ResourceNotFoundException;
import com.example.crud.repo.DealRepository;
import com.example.crud.service.DealService;
import com.example.crud.service.enums.DealStage;

public class DealServiceTest {
	 @Mock
	    private DealRepository dealRepository;

	    @InjectMocks
	    private DealService dealService;

	    private Deal deal;

	    @BeforeEach
	    public void setUp() {
	        MockitoAnnotations.openMocks(this);
	        deal = new Deal();
	        deal.setId("1");
	        deal.setClientName("Acme");
	        deal.setDealType("M&A");
	        deal.setSector("Tech");
	        deal.setCurrentStage(DealStage.PROSPECT);
	        deal.setCreatedBy("user1");
	        deal.setNotes(new ArrayList<>());
	        deal.setCreatedAt(Instant.now());
	        deal.setUpdatedAt(Instant.now());
	    }
	    
	    @Test
	    public void testGetAllDeals() {
	        when(dealRepository.findAll()).thenReturn(List.of(deal));

	        List<Deal> deals = dealService.getAllDeals();

	        assertEquals(1, deals.size());
	    }


	    @Test
	    public void testCreateDeal() {
	        when(dealRepository.save(any(Deal.class))).thenReturn(deal);

	        Deal created = dealService.createDeal(deal, "user1");
	        assertNotNull(created);
	        assertEquals("Acme", created.getClientName());
	        assertEquals(DealStage.PROSPECT, created.getCurrentStage());
	    }
	    
	    @Test
	    public void testCreateDeal_WhenDealValueAndNotesAreNull() {
	        Deal newDeal = new Deal();

	        when(dealRepository.save(any(Deal.class))).thenReturn(newDeal);

	        Deal created = dealService.createDeal(newDeal, "user1");

	        assertEquals(0L, created.getDealValue());
	        assertNotNull(created.getNotes());
	    }
	    
	    @Test
	    public void testAddNote_WhenNotesAreNull() {
	        deal.setNotes(null);

	        when(dealRepository.findById("1")).thenReturn(Optional.of(deal));
	        when(dealRepository.save(any(Deal.class))).thenReturn(deal);

	        Deal updated = dealService.addNote("1", "user1", "First note");

	        assertNotNull(updated.getNotes());
	        assertEquals(1, updated.getNotes().size());
	    }


	    
	    @Test
	    public void testUpdateBasicFields() {
	        Deal updatedDeal = new Deal();
	        updatedDeal.setSummary("Updated summary");
	        updatedDeal.setSector("Finance");
	        updatedDeal.setDealType("Investment");

	        when(dealRepository.findById("1")).thenReturn(Optional.of(deal));
	        when(dealRepository.save(any(Deal.class))).thenReturn(deal);

	        Deal result = dealService.updateBasicFields("1", updatedDeal);

	        assertEquals("Updated summary", result.getSummary());
	        assertEquals("Finance", result.getSector());
	        assertEquals("Investment", result.getDealType());
	    }


	    @Test
	    public void testGetDealById_Found() {
	        when(dealRepository.findById("1")).thenReturn(Optional.of(deal));
	        Deal found = dealService.getDealById("1");
	        assertEquals("Acme", found.getClientName());
	    }

	    @Test
	    public void testGetDealById_NotFound() {
	        when(dealRepository.findById("2")).thenReturn(Optional.empty());
	        assertThrows(ResourceNotFoundException.class, () -> dealService.getDealById("2"));
	    }

	    @Test
	    public void testUpdateStage() {
	        when(dealRepository.findById("1")).thenReturn(Optional.of(deal));
	        when(dealRepository.save(any(Deal.class))).thenReturn(deal);

	        Deal updated = dealService.updateStage("1", DealStage.TERM_SHEET_SUBMITTED);
	        assertEquals(DealStage.TERM_SHEET_SUBMITTED, updated.getCurrentStage());
	    }

	    @Test
	    public void testAddNote() {
	        when(dealRepository.findById("1")).thenReturn(Optional.of(deal));
	        when(dealRepository.save(any(Deal.class))).thenReturn(deal);

	        Deal updated = dealService.addNote("1", "user1", "Initial note");
	        assertEquals(1, updated.getNotes().size());
	        assertEquals("Initial note", updated.getNotes().get(0).getNote());
	    }
	    
	    @Test
	    public void testUpdateDealValue() {
	        when(dealRepository.findById("1")).thenReturn(Optional.of(deal));
	        when(dealRepository.save(any(Deal.class))).thenReturn(deal);

	        Deal updated = dealService.updateDealValue("1", 500000L);

	        assertEquals(500000L, updated.getDealValue());
	    }
	    
	    @Test
	    public void testDeleteDeal() {
	        when(dealRepository.findById("1")).thenReturn(Optional.of(deal));

	        String response = dealService.deleteDeal("1");

	        assertEquals("deleted Successfully", response);
	    }
	    
	    @Test
	    public void testCreateDeal_WhenNotesAlreadyExist() {
	        Deal newDeal = new Deal();
	        newDeal.setDealValue(1000L);
	        newDeal.setNotes(new ArrayList<>()); // 👈 important

	        when(dealRepository.save(any(Deal.class))).thenReturn(newDeal);

	        Deal created = dealService.createDeal(newDeal, "user1");

	        assertEquals(1000L, created.getDealValue());
	        assertNotNull(created.getNotes());
	    }



}
