package com.comfin.commons.querybuilder;

import java.util.ArrayList;
import java.util.List;

import com.comfin.commons.util.AdvanceSearchQueryUtil;
import com.comfin.commons.util.QueryData;
import com.comfin.company.dto.AdvancedSearchRequest;

public class AdvanceSearchQueryBuilder {
	
//	public static QueryData build(AdvancedSearchRequest req) {

//		// Use the new Subquery-based Base Query
//        StringBuilder query = new StringBuilder(AdvanceSearchQueryUtil.BASE_SEARCH_QUERY);
//        List<Object> params = new ArrayList<>();
//
//        // 1. Industry Filter (Direct attribute)
//        if (req.getIndustry() != null && !req.getIndustry().isEmpty()) {
//            query.append(" AND LOWER(cm.industry) = LOWER(?)");
//            params.add(req.getIndustry());
//        }
//
//        // 2. Listing Status Filter (Direct attribute)
//        if (req.getListingDetails() != null && !req.getListingDetails().isEmpty()) {
//            query.append(" AND LOWER(cm.listing_details) = LOWER(?)");
//            params.add(req.getListingDetails());
//        }
//
//        // 3. Financial Filters (Using a sub-select to ensure we match the right year/income)
//        if (req.getFinancialYear() != null || req.getMinOperatingIncome() != null || req.getMaxOperatingIncome() != null) {
//            query.append(" AND EXISTS (SELECT 1 FROM financial_snapshot fs WHERE fs.company_id = cm.company_id");
//            
//            if (req.getFinancialYear() != null) {
//                query.append(" AND fs.year = ?");
//                params.add(req.getFinancialYear());
//            }
//            if (req.getMinOperatingIncome() != null) {
//                query.append(" AND fs.operating_income >= ?");
//                params.add(req.getMinOperatingIncome());
//            }
//            if (req.getMaxOperatingIncome() != null) {
//                query.append(" AND fs.operating_income <= ?");
//                params.add(req.getMaxOperatingIncome());
//            }
//            query.append(")");
//        }
//
//        // 4. Director Details (EXISTS prevents duplication)
////        if (req.getDirectorName() != null && !req.getDirectorName().isEmpty()) {
////            query.append(" AND EXISTS (SELECT 1 FROM management_details md ")
////                 .append("WHERE md.company_id = cm.company_id ")
////                 .append("AND LOWER(md.director_name) LIKE LOWER(?))");
////            params.add("%" + req.getDirectorName() + "%");
////        }
//        if (req.getDirectorName() != null && !req.getDirectorName().trim().isEmpty()) {
//            query.append(" AND EXISTS (SELECT 1 FROM management_details md ")
//                 .append("WHERE md.company_id = cm.company_id ")
//                 .append("AND LOWER(md.director_name) LIKE LOWER(?))");
//            params.add("%" + req.getDirectorName() + "%");
//        }
//
//        // 5. Charge Holders & Amount (EXISTS prevents duplication)
//        if (req.getChargeHolderName() != null || req.getMinChargeAmount() != null) {
//            query.append(" AND EXISTS (SELECT 1 FROM borrowings b WHERE b.company_id = cm.company_id");
//            
//            if (req.getChargeHolderName() != null) {
//                query.append(" AND LOWER(b.charge_holder) LIKE LOWER(?)");
//                params.add("%" + req.getChargeHolderName() + "%");
//            }
//            if (req.getMinChargeAmount() != null) {
//                query.append(" AND b.charge_amount >= ?");
//                params.add(req.getMinChargeAmount());
//            }
//            query.append(")");
//        }
//        
//       
//        return new QueryData(query.toString(), params);
//	}
	public static QueryData build(AdvancedSearchRequest req) {
	    StringBuilder query = new StringBuilder(AdvanceSearchQueryUtil.BASE_SEARCH_QUERY);
	    List<Object> params = new ArrayList<>();

	    // --- STEP 1: SELECT CLAUSE (Indices 1 to 5) ---
	    Integer searchYear = (req.getFinancialYear() != null) ? req.getFinancialYear() : 0;
	    for (int i = 0; i < 5; i++) {
	        params.add(searchYear);
	    }

	    // --- STEP 2: WHERE CLAUSE ---
	    
	    // 1. Industry
	    if (req.getIndustry() != null && !req.getIndustry().trim().isEmpty()) {
	        query.append(" AND LOWER(cm.industry) = LOWER(?)");
	        params.add(req.getIndustry());
	    }

	    // 2. Financial Snapshot (Year and Income Range)
	    if (req.getFinancialYear() != null || req.getMinOperatingIncome() != null || req.getMaxOperatingIncome() != null) {
	        query.append(" AND EXISTS (SELECT 1 FROM financial_snapshot fs WHERE fs.company_id = cm.company_id");
	        
	        if (req.getFinancialYear() != null) {
	            query.append(" AND fs.year = ?");
	            params.add(req.getFinancialYear());
	        }
	        if (req.getMinOperatingIncome() != null) {
	            query.append(" AND fs.operating_income >= ?");
	            params.add(req.getMinOperatingIncome());
	        }
	        if (req.getMaxOperatingIncome() != null) {
	            query.append(" AND fs.operating_income <= ?");
	            params.add(req.getMaxOperatingIncome());
	        }
	        query.append(")");
	    }
	    
	    // 3. Director Filter - FIXED SQL STRING
	    if (req.getDirectorName() != null && !req.getDirectorName().trim().isEmpty()) {
	        query.append(" AND EXISTS (SELECT 1 FROM management_details md WHERE md.company_id = cm.company_id AND LOWER(md.director_name) LIKE LOWER(?))");
	        params.add("%" + req.getDirectorName().trim() + "%");
	    }

	    // 4. Borrowings / Charge Holder - FIXED NESTING
	    if (req.getChargeHolderName() != null && !req.getChargeHolderName().trim().isEmpty()) {
	        query.append(" AND EXISTS (SELECT 1 FROM borrowings b WHERE b.company_id = cm.company_id");
	        query.append(" AND LOWER(b.charge_holder) LIKE LOWER(?)");
	        params.add("%" + req.getChargeHolderName().trim() + "%");

	        if (req.getMinChargeAmount() != null) {
	            query.append(" AND b.charge_amount >= ?");
	            params.add(req.getMinChargeAmount());
	        }
	        query.append(")");
	    }

	    return new QueryData(query.toString(), params);
	}
}