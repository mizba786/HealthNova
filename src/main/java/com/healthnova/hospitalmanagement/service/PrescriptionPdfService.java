package com.healthnova.hospitalmanagement.service;

import com.healthnova.hospitalmanagement.entity.Prescription;
import com.healthnova.hospitalmanagement.repository.PrescriptionRepository;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;

@Service
public class PrescriptionPdfService {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    public byte[] generatePrescriptionPdf(Long id)
            throws Exception {

        Prescription prescription =
                prescriptionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Prescription not found"));

        Document document = new Document();

        ByteArrayOutputStream out =
                new ByteArrayOutputStream();

        PdfWriter.getInstance(document, out);

        document.open();

        Font titleFont =
                new Font(Font.HELVETICA, 22, Font.BOLD);

        Font headingFont =
                new Font(Font.HELVETICA, 16, Font.BOLD);

        Font normalFont =
                new Font(Font.HELVETICA, 12, Font.NORMAL);

        Paragraph hospital =
                new Paragraph(
                        "HealthNova Hospital",
                        titleFont);

        hospital.setAlignment(Element.ALIGN_CENTER);

        document.add(hospital);

        Paragraph address =
                new Paragraph(
                        "Kadiri, Andhra Pradesh, India",
                        normalFont);

        address.setAlignment(Element.ALIGN_CENTER);

        document.add(address);

        document.add(new Paragraph(" "));

        Paragraph title =
                new Paragraph(
                        "PRESCRIPTION",
                        headingFont);

        title.setAlignment(Element.ALIGN_CENTER);

        document.add(title);

        document.add(new Paragraph(" "));

        document.add(
                new Paragraph(
                        "Prescription ID : "
                                + prescription.getPrescriptionId()));

        document.add(
                new Paragraph(
                        "Generated Date : "
                                + LocalDate.now()));

        document.add(new Paragraph(" "));

        PdfPTable table =
                new PdfPTable(2);

        table.setWidthPercentage(100);

        table.addCell("Patient Name");
        table.addCell(
                prescription.getPatientName());

        table.addCell("Doctor Name");
        table.addCell(
                prescription.getDoctorName());

        table.addCell("Diagnosis");
        table.addCell(
                prescription.getDiagnosis());

        table.addCell("Medicines");
        table.addCell(
                prescription.getMedicines());

        table.addCell("Dosage");
        table.addCell(
                prescription.getDosage());

        table.addCell("Instructions");
        table.addCell(
                prescription.getInstructions());

        document.add(table);

        document.add(new Paragraph(" "));
        document.add(new Paragraph(" "));
        document.add(new Paragraph(" "));

        document.add(
                new Paragraph(
                        "Doctor Signature"));

        document.add(
                new Paragraph(
                        "________________________"));

        document.add(new Paragraph(" "));
        document.add(new Paragraph(" "));

        Paragraph footer =
                new Paragraph(
                        "Thank You For Choosing HealthNova Hospital",
                        normalFont);

        footer.setAlignment(Element.ALIGN_CENTER);

        document.add(footer);

        document.close();

        return out.toByteArray();
    }
}