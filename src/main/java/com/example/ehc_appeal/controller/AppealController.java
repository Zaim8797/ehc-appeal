package com.example.ehc_appeal.controller;

import com.example.ehc_appeal.model.Appeal;
import com.example.ehc_appeal.model.AwardCaseResponse;
import com.example.ehc_appeal.service.AppealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appeal")
public class AppealController {

    @Autowired
    private final AppealService appealService;

    public AppealController(AppealService appealService) {
        this.appealService = appealService;
    }

    @GetMapping("/verify-award")
    public AwardCaseResponse verifyAward(
            @RequestParam String awardNumber) {

        return appealService.verifyAward(awardNumber);
    }

    @PostMapping("/register")
    public ResponseEntity<Appeal> registerAppeal(@RequestBody Appeal appeal){
        Appeal savedAppeal = appealService.registerAppeal(appeal);
        return ResponseEntity.ok(savedAppeal);
    }
}
