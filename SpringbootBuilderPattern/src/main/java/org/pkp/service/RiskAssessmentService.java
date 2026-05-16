package org.pkp.service;


import lombok.RequiredArgsConstructor;
import org.pkp.Component.RiskProfileAggregator;
import org.pkp.dto.response.CustomerRiskProfileResponse;
import org.pkp.entity.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RiskAssessmentService {

    private final CustomerService customerService;
    private final TransactionService transactionService;
    private final FraudService fraudService;
    private final ComplaintService complaintService;
    private final CreditScoreService creditScoreService;
    private final RiskProfileAggregator aggregator;

    public CustomerRiskProfileResponse assessRisk(
            String customerId) {

        CustomerEntity customer =
                customerService.getCustomer(customerId);

        TransactionEntity transaction =
                transactionService.getTransactions(customerId);

        FraudEntity fraud =
                fraudService.getFraudData(customerId);

        ComplaintEntity complaint =
                complaintService.getComplaints(customerId);

        CreditScoreEntity credit =
                creditScoreService.getCreditScore(customerId);

        return aggregator.buildRiskProfile(
                customer,
                transaction,
                fraud,
                complaint,
                credit);
    }
}