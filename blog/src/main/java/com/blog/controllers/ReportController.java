package com.blog.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.core.service.Report.ReportService;

@RestController 
@RequestMapping ("/api/report/")
public class ReportController{
    private  ReportService reportService;
    public ReportController(ReportService reportService){
        this.reportService=reportService;
    }
}
