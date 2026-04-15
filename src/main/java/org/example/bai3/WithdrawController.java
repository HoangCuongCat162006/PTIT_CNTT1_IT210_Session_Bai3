package org.example.bai3;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/withdraw")
public class WithdrawController {

    @GetMapping
    public String home() {
        return "Withdraw API is running";
    }

    @PostMapping
    public ResponseEntity<String> withdraw(@Valid @RequestBody WithdrawRequestDto requestDto) {
        return ResponseEntity.ok("Rút tiền thành công");
    }
}