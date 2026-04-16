package com.tms.app.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table(name = "BIDS")
public class Bid {
    @Id
    private int id;
    private int tenderId;
    private int vendorId;
    private String amount;
    private String proposal;
    private String status;
}
