package org.pkp.service;


import org.pkp.entity.ComplaintEntity;
import org.springframework.stereotype.Service;

@Service
public class ComplaintService {

    public ComplaintEntity getComplaints(
            String customerId) {

        return ComplaintEntity.builder()
                .complaintCount(5)
                .lastComplaintType("Unauthorized Transaction")
                .build();
    }
}