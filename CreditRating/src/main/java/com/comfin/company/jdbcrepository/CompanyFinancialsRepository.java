package com.comfin.company.jdbcrepository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.jpa.repository.query.QueryUtils;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.comfin.commons.util.CFQueryUtils;
import com.comfin.company.dto.AdjustedFinancialsDTO;
import com.comfin.company.dto.CompanyFinancialsRequest;
import com.comfin.company.dto.CompanyFinancialsResponse;
import com.comfin.company.dto.IncomeStatementDTO;
import com.comfin.company.dto.RelatedPartyTransactionDTO;
import com.comfin.company.dto.SalesBreakupDTO;
import com.comfin.company.dto.StatutoryDueDTO;

@Repository
public class CompanyFinancialsRepository {
	
	private static final Logger log =
            LoggerFactory.getLogger(CompanyFinancialsRepository.class);

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public CompanyFinancialsResponse getFinancials(CompanyFinancialsRequest request) {
    	
    	 

//        return jdbcTemplate.queryForObject(
//            QueryUtils.GET_COMPANY_FINANCIALS,
//            new Object[]{
//                request.getCompanyId(),
//                request.getPeriodType(),
//                request.getFinancialYear()
//            },
//            (rs, rowNum) -> {
//
//                CompanyFinancialsResponse res = new CompanyFinancialsResponse();
//
//                res.setCompanyId(rs.getInt("company_id"));
//                res.setFinancialYear(rs.getInt("fiscal_year"));
//                res.setPeriodType(rs.getString("period_type"));
//
//                // Balance Sheet
//                BalanceSheetDTO bs = new BalanceSheetDTO();
//                bs.setEquityShareCapital(rs.getDouble("equity_share_capital"));
//                bs.setQuasiEquity(rs.getDouble("quasi_equity"));
//                bs.setTangibleNetWorth(rs.getDouble("tangible_net_worth"));
//                bs.setTotalDebt(rs.getDouble("total_debt"));
//                bs.setShortTermBorrowings(rs.getDouble("short_term_borrowings"));
//                bs.setLongTermBorrowings(rs.getDouble("long_term_borrowings"));
//                bs.setNetBlock(rs.getDouble("net_block"));
//                bs.setCwip(rs.getDouble("cwip"));
//
//                // Profit & Loss
//                ProfitLossDTO pl = new ProfitLossDTO();
//                pl.setNetSales(rs.getDouble("net_sales"));
//                pl.setEbitda(rs.getDouble("ebitda"));
//                pl.setOperatingMargin(rs.getDouble("operating_profit_margin_pct"));
//                pl.setPat(rs.getDouble("pat"));
//
//                // Cash Flow
//                CashFlowDTO cf = new CashFlowDTO();
//                cf.setCfo(rs.getDouble("cfo_operating_cashflow"));
//                cf.setCfi(rs.getDouble("cfi_investing_cashflow"));
//                cf.setCff(rs.getDouble("cff_financing_cashflow"));
//                cf.setNetCashAccruals(rs.getDouble("net_cash_accruals"));
//
//                // Ratios
//                RatioDTO ratio = new RatioDTO();
//                ratio.setGearing(rs.getDouble("gearing_ratio"));
//                ratio.setInterestCoverage(rs.getDouble("interest_coverage"));
//                ratio.setCurrentRatio(rs.getDouble("current_ratio"));
//
//                res.setBalanceSheet(bs);
//                res.setProfitAndLoss(pl);
//                res.setCashFlow(cf);
//                res.setRatios(ratio);
//
//                return res;
//            }
//        );
//    }

 

    	  

    	   
//    	        // 1. Fetch the Summary Data (1-to-1 relations)
//    	        CompanyFinancialsResponse response = jdbcTemplate.query(
//    	            CFQueryUtils.GET_COMPANY_FINANCIAL_SUMMARY,
//    	            rs -> {
//    	                if (rs.next()) {
//    	                    return mapSummary(rs);
//    	                }
//    	                return null;
//    	            },
//    	            request.getCompanyId(),
//    	            request.getFiscalYear()
//    	        );
//
//    	        // 2. If summary exists, fetch the 1-to-Many collections using period_id
//    	        if (response != null && response.getPeriodId() != null) {
//    	            Long pid = response.getPeriodId();
//
//    	            // Fetch Statutory Dues
//    	            response.setStatutoryDues(jdbcTemplate.query(
//    	            		CFQueryUtils.GET_STATUTORY_DUES, 
//    	                (rs, rowNum) -> mapStatutoryDue(rs), 
//    	                pid
//    	            ));
//
//    	            // Fetch Sales Breakup
//    	            response.setSalesBreakup(jdbcTemplate.query(
//    	            		CFQueryUtils.GET_SALES_BREAKUP, 
//    	                (rs, rowNum) -> mapSalesBreakup(rs), 
//    	                pid
//    	            ));
//
//    	            // Fetch Related Party Transactions
//    	            response.setTransactions(jdbcTemplate.query(
//    	            		CFQueryUtils.GET_RELATED_PARTY_TRANSACTIONS, 
//    	                (rs, rowNum) -> mapTransactions(rs), 
//    	                pid
//    	            ));
//    	        }
//
//    	        return response;
//    	    }
    	
    	try {
            CompanyFinancialsResponse response = jdbcTemplate.query(
                    CFQueryUtils.GET_COMPANY_FINANCIAL_SUMMARY,
                    rs -> rs.next() ? mapSummary(rs) : null,
                    request.getCompanyId(),
                    request.getFiscalYear()
            );

            if (response == null) {
                return null;
            }

            Long pid = response.getPeriodId();

            // ✅ Always return empty list instead of null
            response.setStatutoryDues(jdbcTemplate.query(
                    CFQueryUtils.GET_STATUTORY_DUES,
                    (rs, rowNum) -> mapStatutoryDue(rs),
                    pid
            ));

            response.setSalesBreakup(jdbcTemplate.query(
                    CFQueryUtils.GET_SALES_BREAKUP,
                    (rs, rowNum) -> mapSalesBreakup(rs),
                    pid
            ));

            response.setTransactions(jdbcTemplate.query(
                    CFQueryUtils.GET_RELATED_PARTY_TRANSACTIONS,
                    (rs, rowNum) -> mapTransactions(rs),
                    pid
            ));

            return response;

        } catch (EmptyResultDataAccessException ex) {
            log.warn("No data found in DB | companyId={} | correlationId={}",
                    request.getCompanyId(), MDC.get("correlationId"));
            return null;

        } catch (Exception ex) {
            log.error("DB error while fetching financials | companyId={} | correlationId={}",
                    request.getCompanyId(), MDC.get("correlationId"), ex);
            throw new RuntimeException("Database error occurred", ex);
        }
    }


    	    // --- Private Helper Mappers for Cleanliness ---

    	    private CompanyFinancialsResponse mapSummary(ResultSet rs) throws SQLException {
    	        CompanyFinancialsResponse res = new CompanyFinancialsResponse();
    	        res.setPeriodId(rs.getLong("period_id"));
    	        res.setCompanyName(rs.getString("company_name"));
    	        res.setCin(rs.getString("cin"));
    	        res.setFiscalYear(rs.getInt("fiscal_year"));

    	        // Nested DTO: Income Statement
    	        IncomeStatementDTO is = new IncomeStatementDTO();
    	        is.setRevenueFromOperations(rs.getBigDecimal("revenue_from_operations"));
    	        is.setTotalRevenue(rs.getBigDecimal("total_revenue"));
    	        is.setPat(rs.getBigDecimal("net_profit_after_tax"));
    	        res.setIncomeStatement(is);

    	        // Nested DTO: Adjusted Figures
    	        AdjustedFinancialsDTO caf = new AdjustedFinancialsDTO();
    	        caf.setPat(rs.getBigDecimal("adjusted_pat"));
    	        caf.setTangibleNetWorth(rs.getBigDecimal("adjusted_net_worth"));
    	        res.setAdjustedData(caf);

    	        return res;
    	    }

    	    private StatutoryDueDTO mapStatutoryDue(ResultSet rs) throws SQLException {
    	        StatutoryDueDTO dto = new StatutoryDueDTO();
    	        dto.setDueId(rs.getLong("due_id"));
    	        dto.setStatuteName(rs.getString("statute_name"));
    	        dto.setUndisputedAmount(rs.getBigDecimal("undisputed_amount"));
    	        dto.setDisputedAmount(rs.getBigDecimal("disputed_amount"));
    	        dto.setForumWherePending(rs.getString("forum_where_pending"));
    	        dto.setPeriodToWhichItRelates(rs.getString("period_to_which_it_relates"));
    	        return dto;
    	    }

    	    private SalesBreakupDTO mapSalesBreakup(ResultSet rs) throws SQLException {
    	        SalesBreakupDTO dto = new SalesBreakupDTO();
    	        dto.setSalesId(rs.getLong("sales_id"));
    	        
    	        dto.setDomesticManufactured(rs.getBigDecimal("domestic_manufactured"));
    	        dto.setDomesticTraded(rs.getBigDecimal("domestic_traded"));
    	        dto.setDomesticServices(rs.getBigDecimal("domestic_services"));
    	        dto.setDomesticTotal(rs.getBigDecimal("domestic_total"));
    	        
    	        dto.setExportManufactured(rs.getBigDecimal("export_manufactured"));
    	        dto.setExportTraded(rs.getBigDecimal("export_traded"));
    	        dto.setExportServices(rs.getBigDecimal("export_services"));
    	        dto.setExportTotal(rs.getBigDecimal("export_total"));
    	        return dto;
    	    }
    	    
    	    private RelatedPartyTransactionDTO mapTransactions(ResultSet rs) throws SQLException {
    	        RelatedPartyTransactionDTO dto = new RelatedPartyTransactionDTO();
    	        dto.setRptId(rs.getLong("rpt_id"));
    	        dto.setRelatedPartyName(rs.getString("related_party_name"));
    	        dto.setRelationshipType(rs.getString("relationship_type"));
    	        dto.setTransactionType(rs.getString("transaction_type"));
    	        dto.setTransactionValue(rs.getBigDecimal("transaction_value"));
    	        dto.setOutstandingBalance(rs.getBigDecimal("outstanding_balance"));
    	        
    	        // Handling the Boolean column (PostgreSQL 'boolean' or 'char(1)')
    	        dto.setIsAtArmsLength(rs.getBoolean("is_at_arms_length"));
    	        return dto;
    	    }
    	}

