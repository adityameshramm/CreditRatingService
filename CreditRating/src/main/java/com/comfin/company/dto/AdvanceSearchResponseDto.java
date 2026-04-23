package com.comfin.company.dto;

import java.util.List;

public class AdvanceSearchResponseDto {
	

//	private Integer totalRecords;
//    private Integer page;
//    private Integer pageSize;
//
//    private List<AdvSearchCompanySummaryDTO> companies;
//
//	public Integer getTotalRecords() {
//		return totalRecords;
//	}
//
//	public void setTotalRecords(Integer totalRecords) {
//		this.totalRecords = totalRecords;
//	}
//
//	public Integer getPage() {
//		return page;
//	}
//
//	public void setPage(Integer page) {
//		this.page = page;
//	}
//
//	public Integer getPageSize() {
//		return pageSize;
//	}
//
//	public void setPageSize(Integer pageSize) {
//		this.pageSize = pageSize;
//	}
//
//	public List<AdvSearchCompanySummaryDTO> getCompanies() {
//		return companies;
//	}
//
//	public void setCompanies(List<AdvSearchCompanySummaryDTO> companies) {
//		this.companies = companies;
//	}	package com.comfin.company.dto;


	    private List<AdvSearchCompanySummaryDTO> companies;

	    public List<AdvSearchCompanySummaryDTO> getCompanies() {
			return companies;
		}
		public void setCompanies(List<AdvSearchCompanySummaryDTO> companies) {
			this.companies = companies;
		}
		public int getPage() {
			return page;
		}
		public void setPage(int page) {
			this.page = page;
		}
		public int getPageSize() {
			return pageSize;
		}
		public void setPageSize(int pageSize) {
			this.pageSize = pageSize;
		}
		public long getTotalRecords() {
			return totalRecords;
		}
		public void setTotalRecords(long totalRecords) {
			this.totalRecords = totalRecords;
		}
		public int getTotalPages() {
			return totalPages;
		}
		public void setTotalPages(int totalPages) {
			this.totalPages = totalPages;
		}
		public boolean isHasNext() {
			return hasNext;
		}
		public void setHasNext(boolean hasNext) {
			this.hasNext = hasNext;
		}
		public boolean isHasPrevious() {
			return hasPrevious;
		}
		public void setHasPrevious(boolean hasPrevious) {
			this.hasPrevious = hasPrevious;
		}
		private int page;
	    private int pageSize;

	    private long totalRecords;   // total rows in DB
	    private int totalPages;      // derived

	    private boolean hasNext;
	    private boolean hasPrevious;

	    // getters/setters
	}
    
	

