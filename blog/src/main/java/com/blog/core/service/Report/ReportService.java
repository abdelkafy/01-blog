package com.blog.core.service.Report;

import com.blog.core.mappers.Report.ReportMapper;
import com.blog.infrastructure.entity.Report;
import com.blog.infrastructure.repository.Report.ReportRespository;
import com.blog.models.dto.in.Report.CreateReportRequestDTO;

public class ReportService {
    private ReportRespository reportRespository;
    private ReportMapper reportMapper;
    public ReportService(ReportRespository reportRespository,ReportMapper reportMapper){
        this.reportRespository=reportRespository;
        this.reportMapper=reportMapper;
    }
    public void CreateReport(CreateReportRequestDTO createReportRequestDTO){
        Report report = reportMapper.toEntity(createReportRequestDTO);
        reportRespository.save(report);
    }
    
}