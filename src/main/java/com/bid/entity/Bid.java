package com.bid.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bid {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long tenderId;

    @NotNull
    private Long userId;

    @NotNull
    private Double bidAmount;

    private LocalDateTime bidDate = LocalDateTime.now();
}