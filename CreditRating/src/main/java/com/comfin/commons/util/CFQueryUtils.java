package com.comfin.commons.util;



/**
 * Utility class for SQL Constants.
 * Organized by data relationship types to prevent data duplication.
 */
public class CFQueryUtils {

    // 1. Core Financial Snapshot (1-to-1 Relationships)
    // Fetches Header, P&L, Balance Sheet, Ratios, and Adjusted figures in one go.
    public static final String GET_COMPANY_FINANCIAL_SUMMARY = """
        SELECT 
            cm.company_id, cm.company_name, cm.cin, p.fiscal_year, p.period_id,
            
            -- Reported Income Statement
            ris.revenue_from_operations, ris.total_revenue, ris.net_profit_after_tax,
            
            -- Assets & Liabilities
            ra.total_assets, rle.total_equity_and_liabilities,
            
            -- Crisil Adjusted Figures
            caf.pat AS adjusted_pat, 
caf.tangible_net_worth AS adjusted_net_worth, 
caf.ebitda AS adjusted_ebitda,
            
            -- Ratios & Indebtedness
            ir.operating_margin_pct, ir.debt_equity_ratio, ir.current_ratio,
            id.total_indebtedness, id.interest_due_unpaid,
            
            -- Audit Info
            ad.auditor_name, ad.audit_opinion,
            
            -- Operating Statement (CMA Form II)
            cma.net_sales_turnover, cma.sales_variance_percentage
            
        FROM Company_Master cm
        JOIN Financial_Periods p ON cm.company_id = p.company_id
        LEFT JOIN Reported_Income_Statement ris ON p.period_id = ris.period_id
        LEFT JOIN Reported_Assets ra ON p.period_id = ra.period_id
        LEFT JOIN Reported_Liabilities_Equity rle ON p.period_id = rle.period_id
        LEFT JOIN Crisil_Adjusted_Financials caf ON p.period_id = caf.period_id
        LEFT JOIN Interim_Ratios ir ON p.period_id = ir.interim_id
        LEFT JOIN Indebtedness_Details id ON p.period_id = id.period_id
        LEFT JOIN Auditor_Details ad ON p.period_id = ad.period_id
        LEFT JOIN CMA_Form_II_Operating_Statement cma ON p.period_id = cma.period_id
        WHERE cm.company_id = ? 
         AND p.fiscal_year = ?;
    """;

    // 2. Collection Queries (1-to-Many Relationships)
    // These are called separately to avoid the Cartesian Product problem.

    public static final String GET_STATUTORY_DUES = """
        SELECT 
        due_id, 
        statute_name, 
        undisputed_amount, 
        disputed_amount, 
        forum_where_pending, 
        period_to_which_it_relates 
    FROM Statutory_Dues 
    WHERE period_id = ?
    """;

    public static final String GET_SALES_BREAKUP = """
           SELECT 
        sales_id, 
        domestic_manufactured, domestic_traded, domestic_services, domestic_total,
        export_manufactured, export_traded, export_services, export_total
    FROM Sales_Breakup 
    WHERE period_id = ?
    """;

    public static final String GET_RELATED_PARTY_TRANSACTIONS = """
        SELECT 
        rpt_id, 
        related_party_name, 
        relationship_type, 
        transaction_type, 
        transaction_value, 
        outstanding_balance, 
        is_at_arms_length 
    FROM Related_Party_Transactions 
    WHERE period_id = ?
    """;

    // 3. Industry Peer Fetch (Used for benchmarking)
    public static final String GET_INDUSTRY_PEERS = """
        SELECT 
        target.company_id, 
        target.company_name 
    FROM Company_Master target
    JOIN Company_Master source ON target.industry = source.industry
    WHERE source.company_id = ? 
      AND target.company_id != ?
    LIMIT 3
    """;
}
