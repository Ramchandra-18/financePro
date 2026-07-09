package com.financepro.financepro.serviceimpl;

import java.time.LocalDate;
import com.financepro.financepro.dto.VerifyPaymentRequest;
import com.razorpay.Utils;
import org.json.JSONObject;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.financepro.financepro.dto.PaymentDTO;
import com.financepro.financepro.entity.AuditLog;
import com.financepro.financepro.entity.EmiSchedule;
import com.financepro.financepro.entity.Loan;
import com.financepro.financepro.entity.Payment;
import com.financepro.financepro.enums.LoanAccountStatus;
import com.financepro.financepro.enums.PaymentStatus;
import com.financepro.financepro.exception.PaymentException;
import com.financepro.financepro.kafka.event.NotificationEvent;
import com.financepro.financepro.kafka.event.PaymentSuccessEvent;
import com.financepro.financepro.kafka.producer.NotificationProducer;
import com.financepro.financepro.kafka.producer.PaymentProducer;
import com.financepro.financepro.repository.AuditLogRepository;
import com.financepro.financepro.repository.EmiScheduleRepository;
import com.financepro.financepro.repository.LoanRepository;
import com.financepro.financepro.repository.PaymentRepository;
import com.financepro.financepro.service.EmailService;
import com.financepro.financepro.service.NotificationService;
import com.financepro.financepro.service.PaymentService;

@Service
public class PaymentServiceImpl
        implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private EmiScheduleRepository emiRepository;
    @Autowired
    private PaymentProducer paymentProducer;
    @Autowired
    private NotificationProducer notificationProducer;
    @Autowired
    private EmailService emailService;
    @Autowired
    private AuditLogRepository auditLogRepository1;
    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Autowired
    private NotificationService notificationService;
    
    @Value("${razorpay.secret}")
    private String razorpaySecret;

    @Override
    public Payment makePayment(PaymentDTO dto) {

        EmiSchedule emi = emiRepository.findById(dto.getEmiId())
                .orElseThrow(() ->
                        new PaymentException("EMI Not Found"));

        if (emi.isPaid()) {
        	new PaymentException("EMI Already Paid");
        }

        emi.setPaid(true);
        emi.setPaidDate(LocalDate.now());
        emiRepository.save(emi);
        if (!dto.getAmount().equals(emi.getEmiAmount())) {

            throw new RuntimeException(
                    "Incorrect EMI Amount. Expected ₹"
                    + emi.getEmiAmount());
        }
        Payment payment = Payment.builder()
                .amount(dto.getAmount())
                .paymentDate(LocalDate.now())
                .transactionReference(
                        UUID.randomUUID().toString())
                .paymentMode(dto.getPaymentMode())
                .paymentStatus(PaymentStatus.SUCCESS)
                .emiSchedule(emi)
                .build();

        Payment savedPayment =
                paymentRepository.save(payment);
        paymentProducer.publish(

                PaymentSuccessEvent.builder()

                        .paymentId(savedPayment.getPaymentId())

                        .loanId(
                                emi.getLoan().getLoanId())

                        .customerId(
                                emi.getLoan()
                                        .getLoanApplication()
                                        .getCustomer()
                                        .getCustomerId())

                        .customerName(
                                emi.getLoan()
                                        .getLoanApplication()
                                        .getCustomer()
                                        .getUser()
                                        .getFullName())

                        .customerEmail(
                                emi.getLoan()
                                        .getLoanApplication()
                                        .getCustomer()
                                        .getUser()
                                        .getEmail())

                        .amount(savedPayment.getAmount())

                        .paymentReference(
                                savedPayment.getTransactionReference())

                        .paymentTime(
                                java.time.LocalDateTime.now())

                        .build());
        Loan loan = emi.getLoan();

        long pendingEmis =
                emiRepository
                .countByLoanLoanIdAndPaid(
                        loan.getLoanId(),
                        false);

        if (pendingEmis == 0) {

            loan.setLoanStatus(
                    LoanAccountStatus.CLOSED);

            loanRepository.save(loan);

            auditLogRepository.save(

                    AuditLog.builder()

                            .action("LOAN_CLOSED")

                            .performedBy(
                                    loan.getLoanApplication()
                                            .getCustomer()
                                            .getUser()
                                            .getEmail())

                            .description(
                                    "Loan Automatically Closed")

                            .actionTime(
                                    java.time.LocalDateTime.now())

                            .build());

            notificationProducer.publish(

                    NotificationEvent.builder()

                            .userId(
                                    loan.getLoanApplication()
                                            .getCustomer()
                                            .getUser()
                                            .getUserId())

                            .title("Loan Closed")

                            .message(
                                    "Congratulations! Your loan has been closed successfully.")

                            .createdAt(java.time.LocalDateTime.now())

                            .build());

            emailService.sendEmail(

                    loan.getLoanApplication()
                            .getCustomer()
                            .getUser()
                            .getEmail(),

                    "Loan Closed Successfully",

                    "Congratulations!\n\n"

                            + "Your loan "

                            + loan.getLoanNumber()

                            + " has been completely repaid and is now CLOSED.\n\n"

                            + "Thank you for choosing FinancePro.");
        }
//        auditLogRepository1.save(
//                AuditLog.builder()
//                        .action("EMI_PAYMENT")
//                        .performedBy(
//                                emi.getLoan()
//                                        .getLoanApplication()
//                                        .getCustomer()
//                                        .getUser()
//                                        .getEmail())
//                        .description(
//                                "EMI " +
//                                emi.getEmiNumber() +
//                                " paid successfully")
//                        .actionTime(
//                                java.time.LocalDateTime.now())
//                        .build());
//
//        String customerEmail =
//                emi.getLoan()
//                        .getLoanApplication()
//                        .getCustomer()
//                        .getUser()
//                        .getEmail();
//
//        emailService.sendEmail(
//                customerEmail,
//                "EMI Payment Successful",
//                "Dear Customer,\n\n"
//                        + "Your EMI payment has been received successfully.\n\n"
//                        + "Payment Amount: ₹"
//                        + savedPayment.getAmount()
//                        + "\nTransaction ID: "
//                        + savedPayment.getTransactionReference()
//                        + "\nPayment Date: "
//                        + savedPayment.getPaymentDate()
//                        + "\n\nThank you for choosing FinancePro.");

        return savedPayment;
    }
    @Override
    public Payment verifyPayment(
            VerifyPaymentRequest request)
            throws Exception {

    	JSONObject options = new JSONObject();

    	options.put("razorpay_order_id",
    	        request.getRazorpayOrderId());

    	options.put("razorpay_payment_id",
    	        request.getRazorpayPaymentId());

    	options.put("razorpay_signature",
    	        request.getRazorpaySignature());

    	boolean valid =
    	        Utils.verifyPaymentSignature(
    	                options,
    	                razorpaySecret);

        if (!valid) {

            throw new PaymentException(
                    "Invalid Razorpay Signature");
        }

        PaymentDTO dto =
                new PaymentDTO();

        dto.setEmiId(
                request.getEmiId());

        dto.setAmount(
                request.getAmount());

        dto.setPaymentMode(com.financepro.financepro.enums.PaymentMode.UPI);

        Payment payment =
                makePayment(dto);

        payment.setGatewayName(
                "RAZORPAY");

        payment.setCurrency(
                "INR");

        payment.setRazorpayOrderId(
                request.getRazorpayOrderId());

        payment.setRazorpayPaymentId(
                request.getRazorpayPaymentId());

        payment.setRazorpaySignature(
                request.getRazorpaySignature());

        return paymentRepository.save(
                payment);
    }
}