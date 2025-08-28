package com.bid.controller;

import com.bid.entity.Bid;
import com.bid.service.BidService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bids")
public class BidController {

    private final BidService bidService;

    public BidController(BidService bidService) {
        this.bidService = bidService;
    }

    @PostMapping
    public ResponseEntity<Bid> placeBid(@RequestBody Bid bid) {
        return ResponseEntity.ok(bidService.placeBid(bid));
    }

    @GetMapping("/tender/{tenderId}")
    public ResponseEntity<List<Bid>> getBidsForTender(@PathVariable Long tenderId) {
        return ResponseEntity.ok(bidService.getBidsForTender(tenderId));
    }
}