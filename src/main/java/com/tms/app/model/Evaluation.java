package com.tms.app.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table(name = "EVALUATIONS")
public class Evaluation {
    @Id
    private int id;
    private int bidId;
    private int score;
    private String remarks;

}
