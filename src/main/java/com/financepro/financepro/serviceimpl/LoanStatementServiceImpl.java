package com.financepro.financepro.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.dto.LoanStatementDTO;
import com.financepro.financepro.entity.Loan;
import com.financepro.financepro.pdf.WatermarkPageEvent;
import com.financepro.financepro.repository.EmiScheduleRepository;
import com.financepro.financepro.repository.LoanRepository;
import com.financepro.financepro.repository.PaymentRepository;
import com.financepro.financepro.repository.PenaltyRepository;
import com.financepro.financepro.service.LoanStatementService;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class LoanStatementServiceImpl
        implements LoanStatementService {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private EmiScheduleRepository emiRepository;
    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private PenaltyRepository penaltyRepository;

    @Override
    public LoanStatementDTO getStatement(
            Long loanId) {

        Loan loan =
                loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Loan Not Found"));

        Long totalEmis =
                emiRepository.countByLoanLoanId(
                        loanId);

        Long paidEmis =
                emiRepository.countByLoanLoanIdAndPaid(
                        loanId,
                        true);

        Long pendingEmis =
                emiRepository.countByLoanLoanIdAndPaid(
                        loanId,
                        false);

        Long penalties =
                penaltyRepository.countByEmiScheduleLoanLoanId(
                        loanId);

        double totalPrincipalPaid =
                paymentRepository
                        .findByEmiScheduleLoanLoanId(
                                loanId)
                        .stream()
                        .mapToDouble(payment ->
                                payment.getEmiSchedule()
                                       .getPrincipalAmount())
                        .sum();

        Double outstandingBalance =
                loan.getApprovedAmount()
                - totalPrincipalPaid;

        return LoanStatementDTO.builder()
                .loanNumber(
                        loan.getLoanNumber())
                .customerName(
                        loan.getLoanApplication()
                                .getCustomer()
                                .getUser()
                                .getFullName())
                .approvedAmount(
                        loan.getApprovedAmount())
                .totalEmis(
                        totalEmis.intValue())
                .paidEmis(
                        paidEmis)
                .pendingEmis(
                        pendingEmis)
                .penalties(
                        penalties)
                .outstandingBalance(
                        outstandingBalance)
                .build();
    }
    @Override
    public byte[] generatePdf(Long loanId) {

        LoanStatementDTO dto = getStatement(loanId);

        try {
        	

            ByteArrayOutputStream output =
                    new ByteArrayOutputStream();

            Document document =
                    new Document(PageSize.A4);

            PdfWriter writer =
                    PdfWriter.getInstance(
                            document,
                            output);

            writer.setPageEvent(
                    new WatermarkPageEvent());

            document.open();

            Font titleFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            24,
                            BaseColor.BLUE);

            Font headingFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            14);

            Font valueFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA,
                            12);

            Paragraph company =
                    new Paragraph(
                            "FINANCEPRO",
                            titleFont);

            company.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(company);

            Font subFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA,
                            11);

            Paragraph address =
                    new Paragraph(
                            "FinancePro Pvt Ltd\n"
                            + "Bangalore, Karnataka\n"
                            + "support@financepro.com\n"
                            + "www.financepro.com",
                            subFont);

            address.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(address);

            document.add(new Paragraph(" "));

            Paragraph title =
                    new Paragraph(
                            "LOAN STATEMENT",
                            headingFont);

            title.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(title);

            document.add(new Paragraph(" "));

            PdfPTable table =
                    new PdfPTable(2);

            table.setWidthPercentage(100);

            table.setSpacingBefore(10);

            table.setWidths(new int[]{2,3});

            addRow(table,"Loan Number",dto.getLoanNumber());

            addRow(table,"Customer Name",dto.getCustomerName());

            addRow(table,"Approved Amount",
                    "₹ "+dto.getApprovedAmount());

            addRow(table,"Total EMIs",
                    dto.getTotalEmis().toString());

            addRow(table,"Paid EMIs",
                    dto.getPaidEmis().toString());

            addRow(table,"Pending EMIs",
                    dto.getPendingEmis().toString());

            addRow(table,"Penalty Count",
                    dto.getPenalties().toString());

            addRow(table,"Outstanding Balance",
                    "₹ "+String.format("%.2f",
                            dto.getOutstandingBalance()));

            addRow(table,"Generated Date",
                    LocalDate.now().toString());

            document.add(new Paragraph(" "));

            Paragraph emiTitle =
                    new Paragraph(
                            "EMI SUMMARY",
                            headingFont);

            emiTitle.setAlignment(
                    Element.ALIGN_LEFT);

            document.add(emiTitle);

            document.add(
                    new Paragraph(
                            "Total EMIs : "
                            + dto.getTotalEmis()));

            document.add(
                    new Paragraph(
                            "Paid EMIs : "
                            + dto.getPaidEmis()));

            document.add(
                    new Paragraph(
                            "Pending EMIs : "
                            + dto.getPendingEmis()));

            document.add(
                    new Paragraph(
                            "Penalty Count : "
                            + dto.getPenalties()));

            document.add(new Paragraph(" "));
            Paragraph statusTitle =
                    new Paragraph(
                            "LOAN STATUS",
                            headingFont);

            document.add(statusTitle);

            Font statusFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            14,
                            dto.getPendingEmis()==0
                                    ? BaseColor.GREEN
                                    : BaseColor.RED);

            document.add(
                    new Paragraph(
                            dto.getPendingEmis()==0
                                    ? "LOAN CLOSED"
                                    : "LOAN ACTIVE",
                            statusFont));

            document.add(new Paragraph(" "));

            document.add(new Paragraph(" "));

            Paragraph sign =
                    new Paragraph(
                            "Authorized Signatory\nFinancePro Pvt Ltd");

            sign.setAlignment(
                    Element.ALIGN_RIGHT);

            document.add(sign);

            document.add(new Paragraph(" "));

            Paragraph note =
                    new Paragraph(
                            "This is a system generated loan statement.\nNo physical signature is required.",
                            FontFactory.getFont(
                                    FontFactory.HELVETICA,
                                    9));

            note.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(note);

            note.setAlignment(Element.ALIGN_CENTER);

            document.add(note);

            document.close();

            return output.toByteArray();

        }
        catch(Exception e){

            throw new RuntimeException(
                    "Unable to generate PDF");
        }
    }

    private void addRow(
            PdfPTable table,
            String key,
            String value){

        PdfPCell left =
                new PdfPCell(
                        new Phrase(
                                key,
                                FontFactory.getFont(
                                        FontFactory.HELVETICA_BOLD)));

        left.setBackgroundColor(
                BaseColor.LIGHT_GRAY);

        left.setPadding(10);

        PdfPCell right =
                new PdfPCell(
                        new Phrase(value));

        right.setPadding(10);

        table.addCell(left);

        table.addCell(right);
    }

    }
