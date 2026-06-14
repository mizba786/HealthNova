package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.LabTest;
import com.healthnova.hospitalmanagement.repository.LabTestRepository;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;

@Service
public class LabPdfService {

    @Autowired
    private LabTestRepository labTestRepository;

    public byte[] generateLabReportPdf(Long id)
            throws Exception {

        LabTest labTest =
                labTestRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Lab Test Not Found"));

        Document document =
                new Document();

        ByteArrayOutputStream out =
                new ByteArrayOutputStream();

        PdfWriter.getInstance(
                document,
                out);

        document.open();

        Font titleFont =
                new Font(
                        Font.HELVETICA,
                        18,
                        Font.BOLD);

        Paragraph hospital =
                new Paragraph(
                        "HealthNova Hospital",
                        titleFont);

        hospital.setAlignment(
                Element.ALIGN_CENTER);

        document.add(hospital);

        document.add(
                new Paragraph(
                        "Kadiri, Andhra Pradesh, India"));

        document.add(
                new Paragraph(" "));

        Paragraph reportTitle =
                new Paragraph(
                        "LAB TEST REPORT");

        reportTitle.setAlignment(
                Element.ALIGN_CENTER);

        document.add(reportTitle);

        document.add(
                new Paragraph(
                        "Generated Date : "
                                + LocalDate.now()));

        document.add(
                new Paragraph(" "));

        PdfPTable table =
                new PdfPTable(2);

        table.setWidthPercentage(100);

        table.addCell("Test ID");
        table.addCell(
                labTest.getTestId());

        table.addCell("Patient Name");
        table.addCell(
                labTest.getPatientName());

        table.addCell("Doctor Name");
        table.addCell(
                labTest.getDoctorName());

        table.addCell("Test Name");
        table.addCell(
                labTest.getTestName());

        table.addCell("Result");
        table.addCell(
                labTest.getResult());

        table.addCell("Status");
        table.addCell(
                labTest.getStatus());

        table.addCell("Test Date");
        table.addCell(
                String.valueOf(
                        labTest.getTestDate()));

        document.add(table);

        document.add(
                new Paragraph(" "));

        Paragraph sign =
                new Paragraph(
                        "Authorized Signature");

        sign.setAlignment(
                Element.ALIGN_RIGHT);

        document.add(sign);

        document.add(
                new Paragraph(" "));

        Paragraph footer =
                new Paragraph(
                        "Thank you for choosing HealthNova Hospital");

        footer.setAlignment(
                Element.ALIGN_CENTER);

        document.add(footer);

        document.close();

        return out.toByteArray();
    }
}