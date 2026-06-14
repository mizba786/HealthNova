package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.Bill;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;

@Service
public class PdfService {

    public byte[] generateInvoicePdf(Bill bill) {

        try {

            ByteArrayOutputStream out =
                    new ByteArrayOutputStream();

            Document document =
                    new Document();

            PdfWriter.getInstance(document, out);

            document.open();

            // Hospital Name
            Font hospitalFont =
                    new Font(Font.HELVETICA, 22, Font.BOLD);

            Paragraph hospitalName =
                    new Paragraph(
                            "HealthNova Hospital",
                            hospitalFont);

            hospitalName.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(hospitalName);

            // Address
            Paragraph address =
                    new Paragraph(
                            "Kadiri, Andhra Pradesh, India");

            address.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(address);

            document.add(new Paragraph(" "));

            // Invoice Title
            Font invoiceFont =
                    new Font(Font.HELVETICA, 16, Font.BOLD);

            Paragraph invoiceTitle =
                    new Paragraph(
                            "INVOICE #" + bill.getBillId(),
                            invoiceFont);

            invoiceTitle.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(invoiceTitle);

            document.add(new Paragraph(" "));

            // Date
            document.add(
                    new Paragraph(
                            "Generated Date : "
                                    + LocalDate.now()));

            document.add(new Paragraph(" "));

            // Table
            PdfPTable table =
                    new PdfPTable(2);

            table.setWidthPercentage(100);

            table.addCell("Patient Name");
            table.addCell(bill.getPatientName());

            table.addCell("Doctor Name");
            table.addCell(bill.getDoctorName());

            table.addCell("Appointment ID");
            table.addCell(bill.getAppointmentId());

            table.addCell("Treatment");
            table.addCell(bill.getTreatment());

            table.addCell("Amount");
            table.addCell("₹" + bill.getAmount());

            table.addCell("GST");
            table.addCell(bill.getGst() + "%");

            table.addCell("Total Amount");
            table.addCell("₹" + bill.getTotalAmount());

            table.addCell("Payment Status");
            table.addCell(bill.getPaymentStatus());

            document.add(table);

            // Signature Space
            document.add(new Paragraph(" "));
            document.add(new Paragraph(" "));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Authorized Signature"));

            // Footer
            document.add(new Paragraph(" "));
            document.add(new Paragraph(
                    "--------------------------------------------"));

            Paragraph footer =
                    new Paragraph(
                            "Thank you for choosing HealthNova Hospital");

            footer.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(footer);

            document.close();

            return out.toByteArray();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error generating PDF", e);
        }
    }
}