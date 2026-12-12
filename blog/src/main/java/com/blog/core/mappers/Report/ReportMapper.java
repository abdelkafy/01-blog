package com.blog.core.mappers.Report;

import org.springframework.stereotype.Component;

import com.blog.infrastructure.entity.Report;
import com.blog.models.dto.in.Report.CreateReportRequestDTO;

@Component 
public class ReportMapper {
   public Report toEntity(CreateReportRequestDTO createReportRequestDTO){
        Report report = new Report();
        report.setContent(createReportRequestDTO.content());
        return report;
    }
}
