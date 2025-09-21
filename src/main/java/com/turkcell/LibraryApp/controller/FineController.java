package com.turkcell.LibraryApp.controller;

import com.turkcell.LibraryApp.entity.Fine;
import com.turkcell.LibraryApp.rules.MemberBusinessRules;
import com.turkcell.LibraryApp.service.FineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fines")
public class FineController {

    @Autowired
    private FineService fineService;
    
    @Autowired
    private MemberBusinessRules memberBusinessRules;

    @GetMapping("/members/{memberId}")
    public ResponseEntity<List<Fine>> getMemberFines(@PathVariable Long memberId) {
        memberBusinessRules.memberShouldExistWithGivenId(memberId);
        List<Fine> fines = fineService.findFinesByMemberId(memberId);
        return ResponseEntity.ok(fines);
    }

    @PostMapping("/{id}/pay")
    public ResponseEntity<Fine> payFine(@PathVariable Long id) {
        Fine fine = fineService.findById(id);
        if (fine == null) {
            return ResponseEntity.notFound().build();
        }
        
        fine.setIsPaid(true);
        Fine paidFine = fineService.updateFine(fine);
        
        return ResponseEntity.ok(paidFine);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fine> getFineById(@PathVariable Long id) {
        Fine fine = fineService.findById(id);
        if (fine == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(fine);
    }
}