package org.example.studysphere.service.impl;



import org.example.studysphere.entity.Highlight;
import org.example.studysphere.entity.User;
import org.example.studysphere.repository.HighlightRepository;
import org.example.studysphere.repository.UserRepository;
import org.example.studysphere.service.interfaces.ExportService;

import org.springframework.stereotype.Service;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;

import java.io.ByteArrayOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
@Service
public class ExportServiceImpl implements ExportService {

    private final HighlightRepository highlightRepository;
    private final UserRepository userRepository;

    public ExportServiceImpl(HighlightRepository highlightRepository,
                             UserRepository userRepository) {

        this.highlightRepository = highlightRepository;
        this.userRepository = userRepository;
    }

    @Override
    public byte[] exportHighlightsToPdf(String email) {

        try {

            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            List<Highlight> highlights =
                    highlightRepository.findByUser(user);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            Document document = new Document();

            PdfWriter.getInstance(document, outputStream);

            document.open();

            Font titleFont =
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);

            Font headingFont =
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);

            Font normalFont =
                    FontFactory.getFont(FontFactory.HELVETICA, 12);

            document.add(new Paragraph("Highlight Saver", titleFont));

            document.add(new Paragraph(" "));

            int count = 1;

            for (Highlight highlight : highlights) {

                document.add(new Paragraph(
                        "Highlight " + count,
                        headingFont));

                document.add(new Paragraph(
                        "Text: " + safe(highlight.getHighlightedText()),
                        normalFont));

                document.add(new Paragraph(
                        "Title: " + safe(highlight.getPageTitle()),
                        normalFont));

                document.add(new Paragraph(
                        "URL: " + safe(highlight.getPageUrl()),
                        normalFont));

                document.add(new Paragraph(
                        "--------------------------------------------------"));

                document.add(new Paragraph(" "));

                count++;
            }

            document.close();

            return outputStream.toByteArray();

        } catch (Exception e) {

            throw new RuntimeException("Error generating PDF", e);

        }

    }
    private String safe(String value) {

        return value == null ? "" : value;

    }
    @Override
    public byte[] exportHighlightsToWord(String email) {

        try {

            User user = userRepository.findByEmail(email)
                    .orElseThrow(() ->
                            new RuntimeException("User not found"));

            List<Highlight> highlights =
                    highlightRepository.findByUser(user);

            XWPFDocument document = new XWPFDocument();

            // Title
            XWPFParagraph title = document.createParagraph();

            XWPFRun titleRun = title.createRun();

            titleRun.setBold(true);

            titleRun.setFontSize(20);

            titleRun.setText("Highlight Saver");

            titleRun.addBreak();

            titleRun.addBreak();

            int count = 1;

            for (Highlight highlight : highlights) {

                XWPFParagraph heading = document.createParagraph();

                XWPFRun headingRun = heading.createRun();

                headingRun.setBold(true);

                headingRun.setFontSize(15);

                headingRun.setText("Highlight " + count);

                XWPFParagraph body = document.createParagraph();

                XWPFRun bodyRun = body.createRun();

                bodyRun.setFontSize(12);

                bodyRun.setText("Text : " + safe(highlight.getHighlightedText()));

                bodyRun.addBreak();

                bodyRun.setText("Title : " + safe(highlight.getPageTitle()));

                bodyRun.addBreak();

                bodyRun.setText("URL : " + safe(highlight.getPageUrl()));

                bodyRun.addBreak();

                bodyRun.addBreak();

                count++;

            }

            ByteArrayOutputStream output =
                    new ByteArrayOutputStream();

            document.write(output);

            document.close();

            return output.toByteArray();

        }

        catch (Exception e) {

            throw new RuntimeException("Error generating Word document", e);

        }

    }
}