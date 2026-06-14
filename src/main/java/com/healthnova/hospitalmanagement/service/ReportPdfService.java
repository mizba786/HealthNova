package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.dto.ReportDashboardResponse;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;

@Service
public class ReportPdfService {

    public byte[] generateReportPdf(
            ReportDashboardResponse report) {

        try {

            Document document = new Document();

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

            Paragraph title =
                    new Paragraph(
                            "HealthNova Hospital",
                            titleFont);

            title.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(title);

            Paragraph address =
                    new Paragraph(
                            "Kadiri, Andhra Pradesh, India");

            address.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(address);

            document.add(
                    new Paragraph(" "));

            Paragraph reportTitle =
                    new Paragraph(
                            "Hospital Analytics Report");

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

            table.addCell("Total Patients");
            table.addCell(String.valueOf(
                    report.getTotalPatients()));

            table.addCell("Total Doctors");
            table.addCell(String.valueOf(
                    report.getTotalDoctors()));

            table.addCell("Total Appointments");
            table.addCell(String.valueOf(
                    report.getTotalAppointments()));

            table.addCell("Completed Appointments");
            table.addCell(String.valueOf(
                    report.getCompletedAppointments()));

            table.addCell("Pending Appointments");
            table.addCell(String.valueOf(
                    report.getPendingAppointments()));

            table.addCell("Cancelled Appointments");
            table.addCell(String.valueOf(
                    report.getCancelledAppointments()));

            table.addCell("Total Bills");
            table.addCell(String.valueOf(
                    report.getTotalBills()));

            table.addCell("Total Revenue");
            table.addCell(String.valueOf(
                    report.getTotalRevenue()));

            table.addCell("Today's Revenue");
            table.addCell(String.valueOf(
                    report.getTodayRevenue()));

            table.addCell("Monthly Revenue");
            table.addCell(String.valueOf(
                    report.getMonthlyRevenue()));

            table.addCell("Yearly Revenue");
            table.addCell(String.valueOf(
                    report.getYearlyRevenue()));

            table.addCell("Total Prescriptions");
            table.addCell(String.valueOf(
                    report.getTotalPrescriptions()));

            table.addCell("Today's Prescriptions");
            table.addCell(String.valueOf(
                    report.getTodayPrescriptions()));

            table.addCell("Total Medicines");
            table.addCell(String.valueOf(
                    report.getTotalMedicines()));

            table.addCell("Low Stock Medicines");
            table.addCell(String.valueOf(
                    report.getLowStockMedicines()));

            table.addCell("Expired Medicines");
            table.addCell(String.valueOf(
                    report.getExpiredMedicines()));

            document.add(table);

            document.add(
                    new Paragraph(" "));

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

            Paragraph footer2 =
                    new Paragraph(
                            "Generated by HealthNova HMS");

            footer2.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(footer2);

            document.close();

            return out.toByteArray();

        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }
}