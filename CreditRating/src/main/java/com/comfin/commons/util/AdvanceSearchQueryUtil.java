package com.comfin.commons.util;

public class AdvanceSearchQueryUtil {
	
	public static final String BASE_SEARCH_QUERY = """  
     SELECT 
    cm.company_id, 
    cm.company_name, 
    cm.industry, 
    cm.cin, 
    cm.listing_details AS listing_status, 
    cm.registered_address AS registration_office,
    
    -- We add (fs.year = ?) DESC to force the database to pick the search year first
    (SELECT fs.year FROM financial_snapshot fs WHERE fs.company_id = cm.company_id 
     ORDER BY (fs.year = ?) DESC, fs.year DESC LIMIT 1) AS year,
     
    (SELECT COALESCE(fs.operating_income, 0) FROM financial_snapshot fs WHERE fs.company_id = cm.company_id 
     ORDER BY (fs.year = ?) DESC, fs.year DESC LIMIT 1) AS revenue,
     
    (SELECT COALESCE(fs.ebitda, 0) FROM financial_snapshot fs WHERE fs.company_id = cm.company_id 
     ORDER BY (fs.year = ?) DESC, fs.year DESC LIMIT 1) AS ebitda,
     
    (SELECT COALESCE(fs.net_profit, 0) FROM financial_snapshot fs WHERE fs.company_id = cm.company_id 
     ORDER BY (fs.year = ?) DESC, fs.year DESC LIMIT 1) AS net_profit,
     
    (SELECT COALESCE(fs.debt_equity_ratio, 0) FROM financial_snapshot fs WHERE fs.company_id = cm.company_id 
     ORDER BY (fs.year = ?) DESC, fs.year DESC LIMIT 1) AS debt_equity,

    -- RATINGS: Fetch all rating details for the LATEST rating date
    (SELECT COALESCE(rd.rating_symbol, 'NR') FROM rating_details rd 
     WHERE rd.company_id = cm.company_id 
     ORDER BY rd.rating_date DESC LIMIT 1) AS rating_symbol,
     
    (SELECT COALESCE(rd.rating_agency, 'NA') FROM rating_details rd 
     WHERE rd.company_id = cm.company_id 
     ORDER BY rd.rating_date DESC LIMIT 1) AS rating_agency,
     
    (SELECT COALESCE(rd.outlook, 'Stable') FROM rating_details rd 
     WHERE rd.company_id = cm.company_id 
     ORDER BY rd.rating_date DESC LIMIT 1) AS outlook,

    -- COMPLIANCE: Direct join or subquery (using COALESCE for null safety)
    (SELECT COALESCE(sc.status, 'COMPLIANT') FROM statutory_compliance sc 
     WHERE sc.company_id = cm.company_id LIMIT 1) AS compliance_status,
     
    (SELECT COALESCE(sc.delay_days, 0) FROM statutory_compliance sc 
     WHERE sc.company_id = cm.company_id LIMIT 1) AS delay_days,

    -- RISK FLAGS: Boolean check
    EXISTS (SELECT 1 FROM litigation_cases lc WHERE lc.company_id = cm.company_id) AS has_litigation

FROM company_master cm
WHERE 1=1
	    """;
	}
