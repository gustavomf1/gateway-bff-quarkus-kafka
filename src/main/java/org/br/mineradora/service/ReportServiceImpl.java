package org.br.mineradora.service;

import io.opentelemetry.instrumentation.annotations.WithSpan;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.br.mineradora.client.ReportRestClient;
import org.br.mineradora.dto.OpportunityDTO;
import org.br.mineradora.utils.CSVHelper;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.io.ByteArrayInputStream;
import java.util.List;

@ApplicationScoped
public class ReportServiceImpl implements ReportService{
    @Inject
    @RestClient
    ReportRestClient reportRestClient;

    @Override
    @WithSpan("generateCSVOpportunityReport")
    public ByteArrayInputStream generateCSVOpportunityReport() {

        List<OpportunityDTO> opportunityData = reportRestClient.requestOpportunitiesData();
        return CSVHelper.OpportunitiesToCSV(opportunityData);

    }

    @Override
    @WithSpan("getOpportunitiesData")
    public List<OpportunityDTO> getOpportunitiesData() {

        return reportRestClient.requestOpportunitiesData();
    }
}
