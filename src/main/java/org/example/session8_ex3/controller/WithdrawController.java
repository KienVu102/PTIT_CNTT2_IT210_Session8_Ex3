package org.example.session8_ex3.controller;

import jakarta.validation.Valid;
import org.example.session8_ex3.dto.WithdrawDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bank")
public class WithdrawController {

    @PostMapping("/withdraw")
    public ResponseEntity<String> withdraw(@Valid @RequestBody WithdrawDto dto) {
        return ResponseEntity.ok("Yêu cầu rút " + dto.getWithdrawAmount() + " VNĐ đang được xử lý!");
    }
}