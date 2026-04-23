package com.comfin.company.jdbcrepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.comfin.commons.query.CompanyQuery;
import com.comfin.company.dto.CompanyProfileRequestDTO;

@Repository
public class CompanyRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> getCompanyProfile(CompanyProfileRequestDTO request) {

        StringBuilder sql = new StringBuilder(CompanyQuery.GET_COMPANY_PROFILE_BASE);
        List<Object> params = new ArrayList<>();

        if (request.getCompanyName() != null && !request.getCompanyName().isEmpty()) {
            sql.append(" AND company_name ILIKE ? ");
            params.add("%" + request.getCompanyName() + "%");
        }

        if (request.getCompanyId() != null) {
            sql.append(" AND company_id = ? ");
            params.add(request.getCompanyId());
        }

        return jdbcTemplate.queryForList(sql.toString(), params.toArray());
    }
 // ---------------- SIMPLE ----------------

    public Map<String, Object> getBasicInfo(Integer companyId) {
        return jdbcTemplate.queryForMap(CompanyQuery.BASIC_INFO, companyId);
    }

    public Map<String, Object> getSummary(Integer companyId) {
        return jdbcTemplate.queryForMap(CompanyQuery.SUMMARY, companyId);
    }

    // ---------------- LIST ----------------

    public List<Map<String, Object>> getManagement(Integer companyId) {
        return jdbcTemplate.queryForList(CompanyQuery.MANAGEMENT, companyId);
    }

    public List<Map<String, Object>> getShareholding(Integer companyId) {
        return jdbcTemplate.queryForList(CompanyQuery.SHAREHOLDING, companyId);
    }

    public List<Map<String, Object>> getDisclosures(Integer companyId) {
        return jdbcTemplate.queryForList(CompanyQuery.DISCLOSURES, companyId);
    }

    public List<Map<String, Object>> getActivities(Integer companyId) {
        return jdbcTemplate.queryForList(CompanyQuery.ACTIVITIES, companyId);
    }

    public List<Map<String, Object>> getNews(Integer companyId) {
        return jdbcTemplate.queryForList(CompanyQuery.NEWS, companyId);
    }

    // ---------------- JSON ----------------

    public String getFinancialsJson(Integer companyId) {
        return jdbcTemplate.queryForObject(CompanyQuery.FINANCIALS_JSON, String.class, companyId);
    }

    public String getBorrowingsJson(Integer companyId) {
        return jdbcTemplate.queryForObject(CompanyQuery.BORROWINGS_JSON, String.class, companyId);
    }

    public String getLitigationsJson(Integer companyId) {
        return jdbcTemplate.queryForObject(CompanyQuery.LITIGATION_JSON, String.class, companyId);
    }

    public String getComplianceJson(Integer companyId) {
        return jdbcTemplate.queryForObject(CompanyQuery.COMPLIANCE_JSON, String.class, companyId);
    }

    public String getCapitalMarketJson(Integer companyId) {
        return jdbcTemplate.queryForObject(CompanyQuery.CAPITAL_MARKET_JSON, String.class,companyId);
    }
    
    public String getBusinessProfileJson(Integer companyId) {
        return jdbcTemplate.queryForObject(CompanyQuery.PROFILE, String.class,companyId);
    }

    // ---------------- STORED PROCEDURES ----------------

    public String getFinancialSummarySP(Integer companyId) {
        return jdbcTemplate.queryForObject("SELECT get_financial_summary(?)", String.class, companyId);
    }

    public String getBorrowingsSummarySP(Integer companyId) {
        return jdbcTemplate.queryForObject("SELECT get_borrowings_summary(?)", String.class, companyId);
    }

    public String getLitigationSummarySP(Integer companyId) {
        return jdbcTemplate.queryForObject("SELECT get_litigation_summary(?)", String.class, companyId);
    }
}


