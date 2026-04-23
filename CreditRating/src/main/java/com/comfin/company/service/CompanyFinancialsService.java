package com.comfin.company.service;

import com.comfin.company.dto.CompanyFinancialsRequest;
import com.comfin.company.dto.CompanyFinancialsResponse;

public interface CompanyFinancialsService {

    CompanyFinancialsResponse getConsolidatedReport (CompanyFinancialsRequest request);
}
