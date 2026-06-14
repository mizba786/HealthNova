package com.healthnova.hospitalmanagement.controller;

import com.healthnova.hospitalmanagement.dto.ReportDashboardResponse;
import com.healthnova.hospitalmanagement.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import com.healthnova.hospitalmanagement.service.ReportPdfService;
@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;
    @Autowired
    private ReportPdfService reportPdfService;

    @GetMapping("/dashboard")
    public ReportDashboardResponse getDashboardReport() {

        return reportService.getDashboardReport();
    }
    @GetMapping("/pdf")
    public ResponseEntity<byte[]> downloadReportPdf() {

        ReportDashboardResponse report =
                reportService.getDashboardReport();

        byte[] pdf =
                reportPdfService.generateReportPdf(
                        report);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=HospitalReport.pdf")
                .contentType(
                        MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}