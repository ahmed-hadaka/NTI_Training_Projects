package org.hadaka.bankmanagementapi.controller;

import org.hadaka.bankmanagementapi.dto.TransferRequest;
import org.hadaka.bankmanagementapi.dto.TransferResponse;
import org.hadaka.bankmanagementapi.service.TransferService;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/{version}/transfers")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping(version = "1.0+") // accessed by current authenticated user only
    public ResponseEntity<TransferResponse> createTransfer(@Valid @RequestBody TransferRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transferService.transfer(request));
    }


    @PostMapping(path = "/batch", version = "1.0+") // accessed by current authenticated user only
    public ResponseEntity<List<TransferResponse>> createBatchTransfers(
            @RequestBody List<@Valid TransferRequest> requests) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(transferService.transferBatch(new ArrayList<>(requests)));
        // created new Arraylist makes the list mutable (if passed to controller as mutable one) so,
        // it prevents prefilter from working with immutable list which will cuse error.
        // prefilter edit the list behind the scenes
    }

    @GetMapping(path = "/{id}", version = "1.0+") // accessed by admin, employee and current authenticated user
    public ResponseEntity<TransferResponse> getTransfer(@PathVariable Long id) {
        return ResponseEntity.ok(transferService.getTransfer(id));
    }
}
