package com.bid.service;

import com.bid.entity.Bid;
import com.bid.repository.BidRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BidService {

    private final BidRepository bidRepository;

    public BidService(BidRepository bidRepository) {
        this.bidRepository = bidRepository;
    }

    public Bid placeBid(Bid bid) {
        return bidRepository.save(bid);
    }

    public List<Bid> getBidsForTender(Long tenderId) {
        return bidRepository.findByTenderId(tenderId);
    }
}