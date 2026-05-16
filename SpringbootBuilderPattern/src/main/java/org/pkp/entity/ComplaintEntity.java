package org.pkp.entity;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ComplaintEntity {

    private Integer complaintCount;
    private String lastComplaintType;
}