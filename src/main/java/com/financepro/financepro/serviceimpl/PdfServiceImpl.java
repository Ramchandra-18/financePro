package com.financepro.financepro.serviceimpl;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.Loan;
import com.financepro.financepro.repository.LoanRepository;
import com.financepro.financepro.service.PdfService;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class PdfServiceImpl
        implements PdfService {

    @Autowired
    private LoanRepository loanRepository;

    @Override
    public ByteArrayInputStream generateLoanStatementPdf(
            Long loanId) {

        Loan loan =
                loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Loan Not Found"));

        Document document =
                new Document();

        ByteArrayOutputStream out =
                new ByteArrayOutputStream();

        try {

            PdfWriter.getInstance(
                    document,
                    out);

            document.open();

            Font titleFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            18);

            Paragraph title =
                    new Paragraph(
                            "FinancePro Loan Statement",
                            titleFont);

            title.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(title);

            document.add(
                    new Paragraph(" "));

            document.add(
                    new Paragraph(
                            "Loan Number : "
                                    + loan.getLoanNumber()));

            document.add(
                    new Paragraph(
                            "Approved Amount : ₹"
                                    + loan.getApprovedAmount()));

            document.add(
                    new Paragraph(
                            "Interest Rate : "
                                    + loan.getInterestRate()));

            document.add(
                    new Paragraph(
                            "Tenure : "
                                    + loan.getTenureMonths()
                                    + " Months"));

            document.add(
                    new Paragraph(
                            "Status : "
                                    + loan.getLoanStatus()));

            document.close();

        } catch (Exception e) {

            throw new RuntimeException(
                    "PDF Generation Failed");
        }

        return new ByteArrayInputStream(
                out.toByteArray());
    }
}