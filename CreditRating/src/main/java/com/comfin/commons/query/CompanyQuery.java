package com.comfin.commons.query;

public class CompanyQuery {

    public static final String GET_COMPANY_PROFILE_BASE ="SELECT company_id, company_name, industry, ceo, employees " + "FROM company_master WHERE 1=1 ";
    public static final String BASIC_INFO ="SELECT cm.*, f.* FROM company_master cm LEFT JOIN company_factsheet f ON cm.company_id = f.company_id WHERE cm.company_id = ?";
    public static final String SUMMARY ="SELECT * FROM company_summary WHERE company_id = ?";
    public static final String MANAGEMENT ="SELECT * FROM management_details WHERE company_id = ?";
    public static final String SHAREHOLDING ="SELECT * FROM shareholding_pattern WHERE company_id = ?";
    public static final String DISCLOSURES ="SELECT * FROM company_disclosure WHERE company_id = ?";
    public static final String ACTIVITIES ="SELECT * FROM principal_business_activity WHERE company_id = ?";
    public static final String NEWS ="SELECT * FROM company_news WHERE company_id = ?";
    public static final String FINANCIALS_JSON ="SELECT json_agg(fs) FROM financial_snapshot fs WHERE company_id = ?";
    public static final String BORROWINGS_JSON ="SELECT json_agg(b) FROM borrowings b WHERE company_id = ?";
    public static final String LITIGATION_JSON ="SELECT json_agg(l) FROM litigation_cases l WHERE company_id = ?";
    public static final String COMPLIANCE_JSON ="SELECT json_agg(sc) FROM statutory_compliance sc WHERE company_id = ?";
    public static final String CAPITAL_MARKET_JSON ="SELECT row_to_json(c) FROM capital_market_info c WHERE company_id = ?";
    public static final String PROFILE ="SELECT row_to_json(bp) FROM business_profile bp WHERE company_id = ?";

}
