package com.financepro.financepro.serviceimpl;


import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.Customer;
import com.financepro.financepro.entity.Loan;
import com.financepro.financepro.entity.Payment;
import com.financepro.financepro.entity.RecoveryCase;
import com.financepro.financepro.repository.CustomerRepository;
import com.financepro.financepro.repository.LoanRepository;
import com.financepro.financepro.repository.PaymentRepository;
import com.financepro.financepro.repository.RecoveryCaseRepository;
import com.financepro.financepro.service.ExcelExportService;
@Service
public class ExcelExportServiceImpl implements ExcelExportService {
	 @Autowired
	    private CustomerRepository customerRepository;

	    @Autowired
	    private LoanRepository loanRepository;

	    @Autowired
	    private PaymentRepository paymentRepository;

	    @Autowired
	    private RecoveryCaseRepository recoveryRepository;
	    private CellStyle getHeaderStyle(
	            Workbook workbook){

	        CellStyle style =
	                workbook.createCellStyle();

	        Font font =
	                workbook.createFont();

	        font.setBold(true);

	        font.setColor(
	                IndexedColors.WHITE.getIndex());

	        style.setFont(font);

	        style.setFillForegroundColor(
	                IndexedColors.DARK_BLUE.getIndex());

	        style.setFillPattern(
	                FillPatternType.SOLID_FOREGROUND);

	        style.setAlignment(
	                HorizontalAlignment.CENTER);

	        return style;
	    }
	    @Override
	    public byte[] exportCustomers(){

	        try(
	                Workbook workbook =
	                        new XSSFWorkbook();

	                ByteArrayOutputStream out =
	                        new ByteArrayOutputStream()){

	            Sheet sheet =
	                    workbook.createSheet(
	                            "Customers");

	            CellStyle header =
	                    getHeaderStyle(workbook);

	            Row row =
	                    sheet.createRow(0);

	            String headers[] = {

	                    "Customer ID",

	                    "Name",

	                    "PAN",

	                    "Aadhaar",

	                    "Occupation",

	                    "Employer",

	                    "Income",

	                    "KYC"

	            };

	            for(int i=0;i<headers.length;i++){

	                Cell cell =
	                        row.createCell(i);

	                cell.setCellValue(headers[i]);

	                cell.setCellStyle(header);
	            }

	            List<Customer> customers =
	                    customerRepository.findAll();

	            int rowNum = 1;

	            for(Customer customer : customers){

	                Row data =
	                        sheet.createRow(rowNum++);

	                data.createCell(0)
	                        .setCellValue(
	                                customer.getCustomerId());

	                data.createCell(1)
	                        .setCellValue(
	                                customer.getUser()
	                                        .getFullName());

	                data.createCell(2)
	                        .setCellValue(
	                                customer.getPanNumber());

	                data.createCell(3)
	                        .setCellValue(
	                                customer.getAadhaarNumber());

	                data.createCell(4)
	                        .setCellValue(
	                                customer.getOccupation());

	                data.createCell(5)
	                        .setCellValue(
	                                customer.getEmployerName());

	                data.createCell(6)
	                        .setCellValue(
	                                customer.getMonthlyIncome());

	                data.createCell(7)
	                        .setCellValue(
	                                customer.getKycStatus()
	                                        .name());
	            }

	            for(int i=0;i<headers.length;i++){

	                sheet.autoSizeColumn(i);
	            }

	            workbook.write(out);

	            return out.toByteArray();

	        }
	        catch(IOException e){

	            throw new RuntimeException(
	                    "Unable to export Customers");
	        }
	    }
	    @Override
	    public byte[] exportLoans(){

	        try(
	                Workbook workbook =
	                        new XSSFWorkbook();

	                ByteArrayOutputStream out =
	                        new ByteArrayOutputStream()){

	            Sheet sheet =
	                    workbook.createSheet(
	                            "Loans");

	            CellStyle header =
	                    getHeaderStyle(workbook);

	            Row row =
	                    sheet.createRow(0);

	            String headers[] = {

	                    "Loan Number",

	                    "Customer",

	                    "Amount",

	                    "Interest",

	                    "Tenure",

	                    "Status"

	            };

	            for(int i=0;i<headers.length;i++){

	                Cell cell =
	                        row.createCell(i);

	                cell.setCellValue(headers[i]);

	                cell.setCellStyle(header);
	            }

	            List<Loan> loans =
	                    loanRepository.findAll();

	            int rowNum=1;

	            for(Loan loan : loans){

	                Row data =
	                        sheet.createRow(rowNum++);

	                data.createCell(0)
	                        .setCellValue(
	                                loan.getLoanNumber());

	                data.createCell(1)
	                        .setCellValue(
	                                loan.getLoanApplication()
	                                        .getCustomer()
	                                        .getUser()
	                                        .getFullName());

	                data.createCell(2)
	                        .setCellValue(
	                                loan.getApprovedAmount());

	                data.createCell(3)
	                        .setCellValue(
	                                loan.getInterestRate());

	                data.createCell(4)
	                        .setCellValue(
	                                loan.getTenureMonths());

	                data.createCell(5)
	                        .setCellValue(
	                                loan.getLoanStatus()
	                                        .name());
	            }

	            for(int i=0;i<headers.length;i++){

	                sheet.autoSizeColumn(i);
	            }

	            workbook.write(out);

	            return out.toByteArray();

	        }
	        catch(IOException e){

	            throw new RuntimeException(
	                    "Unable to export Loans");
	        }
	    }
	    @Override
	    public byte[] exportPayments() {

	        try (Workbook workbook = new XSSFWorkbook();
	             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

	            Sheet sheet = workbook.createSheet("Payments");

	            CellStyle header = getHeaderStyle(workbook);

	            Row row = sheet.createRow(0);

	            String[] headers = {
	                    "Payment ID",
	                    "Customer",
	                    "Loan Number",
	                    "EMI No",
	                    "Amount",
	                    "Payment Date",
	                    "Mode",
	                    "Status"
	            };

	            for (int i = 0; i < headers.length; i++) {

	                Cell cell = row.createCell(i);

	                cell.setCellValue(headers[i]);

	                cell.setCellStyle(header);
	            }

	            List<Payment> payments =
	                    paymentRepository.findAll();

	            int rowNum = 1;

	            for (Payment payment : payments) {

	                Row data = sheet.createRow(rowNum++);

	                data.createCell(0)
	                        .setCellValue(payment.getPaymentId());

	                data.createCell(1)
	                        .setCellValue(
	                                payment.getEmiSchedule()
	                                        .getLoan()
	                                        .getLoanApplication()
	                                        .getCustomer()
	                                        .getUser()
	                                        .getFullName());

	                data.createCell(2)
	                        .setCellValue(
	                                payment.getEmiSchedule()
	                                        .getLoan()
	                                        .getLoanNumber());

	                data.createCell(3)
	                        .setCellValue(
	                                payment.getEmiSchedule()
	                                        .getEmiNumber());

	                data.createCell(4)
	                        .setCellValue(payment.getAmount());

	                data.createCell(5)
	                        .setCellValue(
	                                payment.getPaymentDate().toString());

	                data.createCell(6)
	                        .setCellValue(
	                                payment.getPaymentMode().name());

	                data.createCell(7)
	                        .setCellValue(
	                                payment.getPaymentStatus().name());
	            }

	            for (int i = 0; i < headers.length; i++) {

	                sheet.autoSizeColumn(i);
	            }

	            workbook.write(out);

	            return out.toByteArray();

	        } catch (IOException e) {

	            throw new RuntimeException(
	                    "Unable to export Payments");
	        }
	    }
	    @Override
	    public byte[] exportRecoveryCases() {

	        try (Workbook workbook = new XSSFWorkbook();
	             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

	            Sheet sheet = workbook.createSheet("Recovery");

	            CellStyle header = getHeaderStyle(workbook);

	            Row row = sheet.createRow(0);

	            String[] headers = {

	                    "Recovery ID",

	                    "Loan Number",

	                    "Agent",

	                    "Created Date",

	                    "Status",

	                    "Remarks"

	            };

	            for (int i = 0; i < headers.length; i++) {

	                Cell cell = row.createCell(i);

	                cell.setCellValue(headers[i]);

	                cell.setCellStyle(header);
	            }

	            List<RecoveryCase> recoveries =
	                    recoveryRepository.findAll();

	            int rowNum = 1;

	            for (RecoveryCase recovery : recoveries) {

	                Row data = sheet.createRow(rowNum++);

	                data.createCell(0)
	                        .setCellValue(
	                                recovery.getRecoveryId());

	                data.createCell(1)
	                        .setCellValue(
	                                recovery.getLoan()
	                                        .getLoanNumber());

	                data.createCell(2)
	                        .setCellValue(
	                                recovery.getAgent()
	                                        .getAgentName());

	                data.createCell(3)
	                        .setCellValue(
	                                recovery.getCreatedDate()
	                                        .toString());

	                data.createCell(4)
	                        .setCellValue(
	                                recovery.getStatus()
	                                        .name());

	                data.createCell(5)
	                        .setCellValue(
	                                recovery.getRemarks());
	            }

	            for (int i = 0; i < headers.length; i++) {

	                sheet.autoSizeColumn(i);
	            }

	            workbook.write(out);

	            return out.toByteArray();

	        } catch (IOException e) {

	            throw new RuntimeException(
	                    "Unable to export Recovery Report");
	        }
	    }
}
