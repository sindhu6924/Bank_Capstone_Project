package com.example.crud.controller;


import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud.Entity.Deal;
import com.example.crud.repo.DealRepository;
import com.example.crud.service.DealService;
import com.example.crud.service.enums.DealStage;

@RestController
@RequestMapping("/api/deals")
@CrossOrigin(origins = "http://localhost:4200")
public class DealController {

	private final DealRepository dealRepository;
	private final DealService dealService;

	public DealController(DealService dealService, DealRepository dealRepository) {
		this.dealService = dealService;
		this.dealRepository = dealRepository;
	}

	@PostMapping
	public Deal createDeal(@RequestBody Deal deal, Authentication authentication) {
		String username = authentication.getName();
	    return dealService.createDeal(deal, username);
	}

	// GET /api/deals
	@GetMapping
	public List<Deal> getAllDeals() {
		return dealService.getAllDeals();
	}

	// GET /api/deals/{id}
	@GetMapping("/{id}")
	public Deal getDeal(@PathVariable String id) {
		return dealService.getDealById(id);
	}

	// PUT /api/deals/{id}
	@PutMapping("/{id}")
	public Deal updateBasicFields(@PathVariable String id, @RequestBody Deal deal) {
		return dealService.updateBasicFields(id, deal);
	}

	// PATCH /api/deals/{id}/stage
	@PatchMapping("/{id}/stage")
	public Deal updateStage(@PathVariable String id, @RequestBody Map<String, String> body) {
		try {
			DealStage stage = DealStage.valueOf(body.get("stage"));
			return dealService.updateStage(id, stage);
		} catch (IllegalArgumentException ex) {
			throw new IllegalArgumentException("Invalid deal stage");
		}
	}

	// PATCH /api/deals/{id}/value (ADMIN only)
	@PatchMapping("/{id}/value")
	@PreAuthorize("hasAuthority('ADMIN')")
	public Deal updateDealValue(@PathVariable String id, @RequestBody Map<String, Long> body) {
		return dealService.updateDealValue(id, body.get("value"));
	}

	// POST /api/deals/{id}/notes
	@PostMapping("/{id}/notes")
	public Deal addNote(
	    @PathVariable String id,
	    @RequestBody Map<String, String> body,
	    Authentication authentication
	) {
	    return dealService.addNote(id, authentication.getName(), body.get("note"));
	}


	// DELETE /api/deals/{id} (ADMIN only)
	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> deleteDeal(@PathVariable String id) {
	    dealService.deleteDeal(id);
	    return ResponseEntity.noContent().build();
	}

}
