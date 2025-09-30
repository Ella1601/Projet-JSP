package com.example.servlet;

import com.example.dao.CommandeDAO;
import com.example.dao.LigneCommandeDAO;
import com.example.model.Commande;
import com.example.model.LigneCommande;
import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.HorizontalAlignment;
import com.itextpdf.layout.properties.TextAlignment;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.List;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import com.itextpdf.layout.properties.UnitValue;


@WebServlet("/facture-pdf")
public class FacturePDFServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idcom = request.getParameter("idcom");

        if (idcom == null || idcom.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID commande manquant");
            return;
        }

        try {
            Commande commande = CommandeDAO.findById(idcom);
            List<LigneCommande> lignes = LigneCommandeDAO.findByCommandeId(idcom);

            // Dossier de destination côté serveur
            String directoryPath = getServletContext().getRealPath("/pdf/");
            File directory = new File(directoryPath);
            if (!directory.exists()) {
                directory.mkdirs();
            }

// Chemin du fichier PDF sur le disque
            String fileName = "facture_" + idcom + ".pdf";
            File file = new File(directory, fileName);

// Utilisation d’un flux mémoire pour écrire une seule fois et rediriger vers deux flux
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PdfWriter memoryWriter = new PdfWriter(baos);
            PdfDocument pdfDoc = new PdfDocument(memoryWriter);
            Document document = new Document(pdfDoc);

// (La génération du contenu PDF reste inchangée ici)

            // Mise en forme
            PdfFont titleFont = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
            PdfFont headerFont = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
            PdfFont bodyFont = PdfFontFactory.createFont(StandardFonts.HELVETICA);
            DecimalFormat df = new DecimalFormat("###,###");

            document.add(new Paragraph("RESTAURANT").setFont(titleFont).setFontSize(16).setBold().setTextAlignment(TextAlignment.CENTER));
            document.add(new Paragraph("\nCode Commande : " + idcom).setFont(bodyFont).setTextAlignment(TextAlignment.CENTER));
            assert commande != null;
            document.add(new Paragraph("Nom du Client : " + commande.getNomcli()).setFont(bodyFont));
            document.add(new Paragraph("Table : " + (commande.getNomTable() != null ? commande.getNomTable() : "-")).setFont(bodyFont));

            float[] columnWidths = {4, 2, 1, 2};
            Table table = new Table(columnWidths);
            table.setWidth(UnitValue.createPercentValue(100)); // largeur 100%
            table.setHorizontalAlignment(HorizontalAlignment.CENTER);
            table.setTextAlignment(TextAlignment.CENTER);

            table.addHeaderCell(new Cell().add(new Paragraph("Menu").setFont(headerFont)).setTextAlignment(TextAlignment.CENTER));
            table.addHeaderCell(new Cell().add(new Paragraph("PU (Ar)").setFont(headerFont)).setTextAlignment(TextAlignment.CENTER));
            table.addHeaderCell(new Cell().add(new Paragraph("Unité").setFont(headerFont)).setTextAlignment(TextAlignment.CENTER));
            table.addHeaderCell(new Cell().add(new Paragraph("Total (Ar)").setFont(headerFont)).setTextAlignment(TextAlignment.CENTER));

            double total = 0;
            for (LigneCommande l : lignes) {
                int pu = l.getPu();
                int quantite = l.getQuantite();
                double sousTotal = pu * quantite;

                table.addCell(new Cell().add(new Paragraph(l.getNomplat()).setFont(bodyFont)));
                table.addCell(new Cell().add(new Paragraph(df.format(pu)).setFont(bodyFont)).setTextAlignment(TextAlignment.RIGHT));
                table.addCell(new Cell().add(new Paragraph(String.valueOf(quantite)).setFont(bodyFont)).setTextAlignment(TextAlignment.CENTER));
                table.addCell(new Cell().add(new Paragraph(df.format(sousTotal)).setFont(bodyFont)).setTextAlignment(TextAlignment.RIGHT));

                total += sousTotal;
            }

            document.add(table);

            document.add(new Paragraph("TOTAL : " + df.format(total) + " Ariary").setFont(headerFont).setTextAlignment(TextAlignment.RIGHT));

            document.close(); // termine le document

// Écrit le contenu généré en mémoire dans le fichier
            try (OutputStream fileOut = new FileOutputStream(file);
                 OutputStream responseOut = response.getOutputStream()) {

                byte[] pdfBytes = baos.toByteArray();
                fileOut.write(pdfBytes);           // Enregistre sur disque
                response.setContentType("application/pdf");
                response.setHeader("Content-Disposition", "inline; filename=" + fileName);
                responseOut.write(pdfBytes);       // Envoie au navigateur
                responseOut.flush();
            }


        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erreur lors de la génération du PDF : " + e.getMessage());
        }
    }
}
