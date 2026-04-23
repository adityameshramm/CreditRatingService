package com.comfin.company.serviceImpl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.comfin.company.dto.CompanyFinancialsRequest;
import com.comfin.company.dto.CompanyFinancialsResponse;
import com.comfin.company.jdbcrepository.CompanyFinancialsRepository;
import com.comfin.company.service.CompanyFinancialsService;

@Service
public class CompanyFinancialsServiceImpl implements CompanyFinancialsService {

    private final CompanyFinancialsRepository repository;

    public CompanyFinancialsServiceImpl(CompanyFinancialsRepository repository) {
        this.repository = repository;
    }

    @Override
    public CompanyFinancialsResponse getConsolidatedReport(CompanyFinancialsRequest request) {
        

        // 1. Data Retrieval
        CompanyFinancialsResponse report = repository.getFinancials(request);

     

        // 2. Sectional Filtering (Utility of the DTO)
        // If the user only requested specific sections, nullify the rest to save bandwidth
        filterRequestedSections(report, request.getSections());

        // 3. Business Logic: Risk Flags & Calculations
        // This is what makes it a "Credit Rating" app rather than just a DB viewer
        calculateRiskIndicators(report);

        return report;
    }

    private void filterRequestedSections(CompanyFinancialsResponse report, List<String> sections) {
        if (sections == null || sections.isEmpty()) return;

        if (!sections.contains("STATUTORY_DUES")) report.setStatutoryDues(null);
        if (!sections.contains("SALES_BREAKUP")) report.setSalesBreakup(null);
        if (!sections.contains("RELATED_PARTY")) report.setTransactions(null);
    }

//    private void calculateRiskIndicators(CompanyFinancialsResponse report) {
//        // Example: If Interest Due & Unpaid > 0, it's a critical red flag in Credit Rating
//        if (report.getInterestDueUnpaid() != null && 
//            report.getInterestDueUnpaid().compareTo(BigDecimal.ZERO) > 0) {
//            report.setRiskStatus("CRITICAL_RED_FLAG");
//            report.setRatingNote("Immediate Attention: Unpaid Interest detected.");
//        }
//    }
    private void calculateRiskIndicators(CompanyFinancialsResponse report) {
        // Start with a default status
        report.setRiskStatus("STABLE");
        report.setRatingNote("Company financials are within acceptable parameters.");

        // Rule 1: Liquidity Check (Current Ratio < 1.0 is risky)
        if (report.getCurrentRatio() != null && 
            report.getCurrentRatio().compareTo(BigDecimal.ONE) < 0) {
            report.setRiskStatus("WATCHLIST");
            report.setRatingNote("Liquidity Stress: Current Ratio is below 1.0.");
        }

        // Rule 2: Solvency Check (Debt/Equity > 3.0 is aggressive)
        if (report.getDebtEquityRatio() != null && 
            report.getDebtEquityRatio().compareTo(new BigDecimal("3.0")) > 0) {
            report.setRiskStatus("HIGH_LEVERAGE");
            report.setRatingNote("High Debt: Debt-to-Equity ratio exceeds threshold.");
        }

        // Rule 3: The "Critical" Override (Interest Unpaid)
        // This overrides lower-level warnings because it's a default-like event
        if (report.getInterestDueUnpaid() != null && 
            report.getInterestDueUnpaid().compareTo(BigDecimal.ZERO) > 0) {
            report.setRiskStatus("CRITICAL_RED_FLAG");
            report.setRatingNote("Immediate Attention: Unpaid Interest detected. High risk of default.");
        }
    }
}