package com.tms.app.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Table(name = "TENDERS")
@Data
public class Tender {
    @Id
    private int id;
    private String title;
    private String description;
    private LocalDate deadline;
    private String status;
    @Column("CREATED_AT")
    private LocalDateTime createdAt;
    @Column("CREATED_BY")
    private int createdBy;
}
