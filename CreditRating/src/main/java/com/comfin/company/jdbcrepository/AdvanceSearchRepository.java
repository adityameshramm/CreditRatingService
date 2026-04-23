package com.comfin.company.jdbcrepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.comfin.commons.querybuilder.AdvanceSearchQueryBuilder;
import com.comfin.commons.util.QueryData;
import com.comfin.company.converter.AdvanceSearchMapper;
import com.comfin.company.dto.AdvSearchCompanySummaryDTO;
import com.comfin.company.dto.AdvanceSearchResponseDto;
import com.comfin.company.dto.AdvancedSearchRequest;

@Repository
public class AdvanceSearchRepository {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
//	public List<AdvSearchCompanySummaryDTO> advancedsearch(AdvancedSearchRequest request) {
		
//		QueryData queryData = AdvanceSearchQueryBuilder.build(request);
//		
////		System.out.println("DEBUG START ------------------");
////		System.out.println("Request Year: " + request.getFinancialYear());
////		System.out.println("Generated SQL: " + queryData.getQuery());
////		System.out.println("Parameters: " + queryData.getParams());
////		System.out.println("DEBUG END --------------------");
//		
//		List<Map<String , Object>> rows = jdbcTemplate.queryForList(
//				queryData.getQuery(),
//				queryData.getParams().toArray()
//				);
//		
//		return rows.stream()
//				.map(AdvanceSearchMapper::map)
//				.toList();	        
//	}
		
		public AdvanceSearchResponseDto advancedsearch(AdvancedSearchRequest request) {

		    QueryData queryData = AdvanceSearchQueryBuilder.build(request);

		    // ---------------- COUNT QUERY ----------------
		    String countQuery = "SELECT COUNT(*) FROM (" + queryData.getQuery() + ") AS count_query";

		    Long totalRecords = jdbcTemplate.queryForObject(
		            countQuery,
		            queryData.getParams().toArray(),
		            Long.class
		    );

		    // ---------------- MAIN QUERY ----------------
		    StringBuilder finalQuery = new StringBuilder(queryData.getQuery());

		    // ✅ Sorting (whitelist)
		    String sortBy = switch (request.getSortBy()) {
		        case "company_id", "name", "industry" -> request.getSortBy();
		        default -> "company_id";
		    };

		    String direction = request.getSortDirection().equalsIgnoreCase("desc") ? "DESC" : "ASC";

		    finalQuery.append(" ORDER BY ").append(sortBy).append(" ").append(direction);

		    // ✅ Pagination
		    int page = request.getPage();
		    int pageSize = request.getPageSize();
		    int offset = page * pageSize;

		    finalQuery.append(" LIMIT ? OFFSET ?");

		    List<Object> params = new ArrayList<>(queryData.getParams());
		    params.add(pageSize);
		    params.add(offset);

		    List<Map<String, Object>> rows = jdbcTemplate.queryForList(
		            finalQuery.toString(),
		            params.toArray()
		    );

		    List<AdvSearchCompanySummaryDTO> companies =
		            rows.stream().map(AdvanceSearchMapper::map).toList();

		    // ---------------- BUILD RESPONSE ----------------
		    AdvanceSearchResponseDto response = new AdvanceSearchResponseDto();
		    response.setCompanies(companies);
		    response.setPage(page);
		    response.setPageSize(pageSize);
		    response.setTotalRecords(totalRecords);

		    int totalPages = (int) Math.ceil((double) totalRecords / pageSize);
		    response.setTotalPages(totalPages);

		    response.setHasNext(page < totalPages - 1);
		    response.setHasPrevious(page > 0);

		    return response;
		}

}
