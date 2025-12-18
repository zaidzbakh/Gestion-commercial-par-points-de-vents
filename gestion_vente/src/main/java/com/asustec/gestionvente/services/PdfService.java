package com.asustec.gestionvente.services;

import com.asustec.gestionvente.dto.ProduitPrixDTO;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import com.lowagie.text.pdf.draw.LineSeparator;

import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;

@Service
public class PdfService {

    public byte[] genererFacturePDF(ProduitPrixDTO produit, int quantite) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            Document document = new Document(PageSize.A4, 50, 50, 50, 50);
            PdfWriter writer = PdfWriter.getInstance(document, baos);
            
            document.open();

            // ===== EN-TÊTE AVEC LOGO/TITRE =====
            PdfPTable headerTable = new PdfPTable(1);
            headerTable.setWidthPercentage(100);
            headerTable.setSpacingAfter(20f);
            
            PdfPCell headerCell = new PdfPCell();
            headerCell.setBorder(Rectangle.NO_BORDER);
            headerCell.setBackgroundColor(new Color(102, 126, 234)); // #667eea
            headerCell.setPadding(20f);
            
            Font companyFont = new Font(Font.HELVETICA, 28, Font.BOLD, Color.WHITE);
            Paragraph companyName = new Paragraph("ASUSTEC COMPANY", companyFont);
            companyName.setAlignment(Element.ALIGN_CENTER);
            
            Font taglineFont = new Font(Font.HELVETICA, 10, Font.NORMAL, Color.WHITE);
            Paragraph tagline = new Paragraph("Gestion des ventes professionnelle", taglineFont);
            tagline.setAlignment(Element.ALIGN_CENTER);
            tagline.setSpacingBefore(5f);
            
            headerCell.addElement(companyName);
            headerCell.addElement(tagline);
            headerTable.addCell(headerCell);
            document.add(headerTable);

            // ===== TITRE FACTURE =====
            Font titleFont = new Font(Font.HELVETICA, 24, Font.BOLD, new Color(102, 126, 234));
            Paragraph title = new Paragraph("FACTURE", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(10f);
            document.add(title);
            
            Font subtitleFont = new Font(Font.HELVETICA, 10, Font.ITALIC, Color.GRAY);
            Paragraph subtitle = new Paragraph("Génération automatique", subtitleFont);
            subtitle.setAlignment(Element.ALIGN_CENTER);
            subtitle.setSpacingAfter(30f);
            document.add(subtitle);

            // ===== LIGNE DE SÉPARATION =====
            LineSeparator line = new LineSeparator();
            line.setLineColor(new Color(102, 126, 234));
            line.setLineWidth(2f);
            document.add(new Chunk(line));
            document.add(new Paragraph(" ")); // Espace

            // ===== INFORMATIONS PRODUIT =====
            PdfPTable infoTable = new PdfPTable(2);
            infoTable.setWidthPercentage(100);
            infoTable.setWidths(new float[]{40f, 60f});
            infoTable.setSpacingBefore(20f);
            infoTable.setSpacingAfter(20f);
            
            Font labelFont = new Font(Font.HELVETICA, 11, Font.BOLD, new Color(51, 51, 51));
            Font valueFont = new Font(Font.HELVETICA, 11, Font.NORMAL, new Color(51, 51, 51));
            
            // Produit
            addInfoRow(infoTable, "📦 Produit :", produit.getLibelle(), labelFont, valueFont);
            
            // Code
            addInfoRow(infoTable, "🔖 Code produit :", produit.getCode(), labelFont, valueFont);
            
            // Prix unitaire
            addInfoRow(infoTable, "💰 Prix unitaire :", 
                      produit.getPrixUnitaire() + " DH", labelFont, valueFont);
            
            // Quantité
            addInfoRow(infoTable, "🛒 Quantité :", 
                      String.valueOf(quantite), labelFont, valueFont);
            
            document.add(infoTable);

            // ===== LIGNE DE SÉPARATION =====
            document.add(new Chunk(line));
            document.add(new Paragraph(" "));

            // ===== TOTAL =====
            double total = produit.getPrixUnitaire() * quantite;
            
            PdfPTable totalTable = new PdfPTable(2);
            totalTable.setWidthPercentage(100);
            totalTable.setWidths(new float[]{70f, 30f});
            totalTable.setSpacingBefore(20f);
            
            PdfPCell totalLabelCell = new PdfPCell();
            totalLabelCell.setBorder(Rectangle.NO_BORDER);
            totalLabelCell.setPadding(15f);
            totalLabelCell.setBackgroundColor(new Color(102, 126, 234, 30)); // Transparent
            totalLabelCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
            
            Font totalLabelFont = new Font(Font.HELVETICA, 16, Font.BOLD, new Color(102, 126, 234));
            Paragraph totalLabel = new Paragraph("MONTANT TOTAL :", totalLabelFont);
            totalLabelCell.addElement(totalLabel);
            
            PdfPCell totalValueCell = new PdfPCell();
            totalValueCell.setBorder(Rectangle.NO_BORDER);
            totalValueCell.setPadding(15f);
            totalValueCell.setBackgroundColor(new Color(102, 126, 234));
            totalValueCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            totalValueCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
            
            Font totalValueFont = new Font(Font.HELVETICA, 20, Font.BOLD, Color.WHITE);
            Paragraph totalValue = new Paragraph(total + " DH", totalValueFont);
            totalValueCell.addElement(totalValue);
            
            totalTable.addCell(totalLabelCell);
            totalTable.addCell(totalValueCell);
            document.add(totalTable);

            // ===== PIED DE PAGE =====
            document.add(new Paragraph(" "));
            document.add(new Paragraph(" "));
            
            Font footerFont = new Font(Font.HELVETICA, 9, Font.ITALIC, Color.GRAY);
            Paragraph footer = new Paragraph(
                "Merci pour votre confiance | Asustec Company © 2025", 
                footerFont
            );
            footer.setAlignment(Element.ALIGN_CENTER);
            document.add(footer);

            document.close();
            return baos.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Erreur PDF : " + e.getMessage(), e);
        }
    }
    
    // Méthode helper pour ajouter une ligne d'information
    private void addInfoRow(PdfPTable table, String label, String value, 
                           Font labelFont, Font valueFont) {
        // Cellule label
        PdfPCell labelCell = new PdfPCell();
        labelCell.setBorder(Rectangle.NO_BORDER);
        labelCell.setPadding(10f);
        labelCell.setBackgroundColor(new Color(248, 249, 250));
        labelCell.addElement(new Paragraph(label, labelFont));
        
        // Cellule valeur
        PdfPCell valueCell = new PdfPCell();
        valueCell.setBorder(Rectangle.NO_BORDER);
        valueCell.setPadding(10f);
        valueCell.setBackgroundColor(Color.WHITE);
        valueCell.addElement(new Paragraph(value, valueFont));
        
        table.addCell(labelCell);
        table.addCell(valueCell);
    }
}