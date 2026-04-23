package com.comfin.company.converter;

import java.util.Map;

import com.comfin.company.dto.AdvSearchCompanySummaryDTO;
import com.comfin.company.dto.BasicInfoDTO;
import com.comfin.company.dto.ComplianceDTO;
import com.comfin.company.dto.FinancialSummaryDTO;
import com.comfin.company.dto.RatingDTO;
import com.comfin.company.dto.RiskFlagsDTO;

public class AdvanceSearchMapper {

	public static AdvSearchCompanySummaryDTO map(Map<String, Object> row) {

		AdvSearchCompanySummaryDTO dto = new AdvSearchCompanySummaryDTO();

        dto.setCompanyId((Integer) row.get("company_id"));
        dto.setCompanyName((String) row.get("company_name"));
        dto.setIndustry((String) row.get("industry"));

        // Basic Info
        BasicInfoDTO basic = new BasicInfoDTO();
        basic.setCin((String) row.get("cin"));
        basic.setListingDetails((String) row.get("listing_status"));
        basic.setRegistrationAddress((String) row.get("registration_office"));
        dto.setBasicInfo(basic);

        // Financial
        FinancialSummaryDTO fin = new FinancialSummaryDTO();
        fin.setYear((Integer) row.get("year"));
        fin.setRevenue(getDouble(row.get("revenue")));
        fin.setEbitda(getDouble(row.get("ebitda")));
        fin.setNetProfit(getDouble(row.get("net_profit")));
        fin.setDebtEquity(getDouble(row.get("debt_equity_ratio")));
        dto.setFinancialSummary(fin);

        // Rating
        RatingDTO rating = new RatingDTO();
        rating.setAgency((String) row.get("rating_agency"));
        rating.setRating((String) row.get("rating_symbol"));
        rating.setOutlook((String) row.get("outlook"));
        dto.setRating(rating);

        // Compliance
        ComplianceDTO comp = new ComplianceDTO();
        comp.setStatus((String) row.get("compliance_status"));
        comp.setDelayDays((Integer) row.get("delay_days"));
        dto.setCompliance(comp);

        // Risk
//        RiskFlagsDTO risk = new RiskFlagsDTO();
//        risk.setHasLitigation((Boolean) row.get("has_litigation"));
//        risk.setHighDebt(getDouble(row.get("debt_equity_ratio")) > 2);
//        dto.setRiskFlags(risk); commenting because of Null pointer exception check Gemini and gpt
        
        RiskFlagsDTO risk = new RiskFlagsDTO();
        risk.setHasLitigation(Boolean.TRUE.equals(row.get("has_litigation")));

        Double de = getDouble(row.get("debt_equity_ratio"));
        risk.setHighDebt(de != null && de > 2);

        dto.setRiskFlags(risk);


        return dto;
    }

    private static Double getDouble(Object val) {
        return val == null ? null : ((Number) val).doubleValue();
    }
}

