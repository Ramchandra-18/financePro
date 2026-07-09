package com.financepro.financepro.serviceimpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.AuditLog;
import com.financepro.financepro.entity.EmiSchedule;
import com.financepro.financepro.entity.Penalty;
import com.financepro.financepro.exception.EmiNotFoundException;
import com.financepro.financepro.exception.PenaltyException;
import com.financepro.financepro.repository.AuditLogRepository;
import com.financepro.financepro.repository.EmiScheduleRepository;
import com.financepro.financepro.repository.PenaltyRepository;
import com.financepro.financepro.service.NotificationService;
import com.financepro.financepro.service.PenaltyService;

@Service
public class PenaltyServiceImpl
        implements PenaltyService {

    @Autowired
    private PenaltyRepository penaltyRepository;
    @Autowired
    private NotificationService notificationService;

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Autowired
    private EmiScheduleRepository emiRepository;

    @Override
    public Penalty createPenalty(Long emiId) {

        EmiSchedule emi =
                emiRepository.findById(emiId)
                .orElseThrow(() ->
                new EmiNotFoundException(
                        "EMI Not Found"));

        if (emi.isPaid()) {
        	throw new PenaltyException(
        	        "Penalty cannot be added. EMI already paid.");
        }

        if (!emi.getDueDate()
                .isBefore(LocalDate.now())) {

        	throw new PenaltyException(
        	        "EMI is not overdue.");
        }

        Penalty penalty =
                Penalty.builder()
                .penaltyAmount(500.0)
                .reason("Late EMI Payment")
                .penaltyDate(LocalDate.now())
                .emiSchedule(emi)
                .build();

        return penaltyRepository.save(penalty);
    }

    @Override
    public List<Penalty> getAllPenalties() {

        return penaltyRepository.findAll();
    }

    @Override
    public List<Penalty> getLoanPenalties(
            Long loanId) {

        return penaltyRepository
                .findByEmiScheduleLoanLoanId(
                        loanId);
    }
    @Override
    @Scheduled(cron = "0 0 9 * * ?")
    public void generateAutomaticPenalties() {

        List<EmiSchedule> emis =
                emiRepository.findAll();

        for (EmiSchedule emi : emis) {

            if (emi.isPaid()) {
                continue;
            }

            if (!emi.getDueDate()
                    .isBefore(LocalDate.now())) {
                continue;
            }

            if (penaltyRepository.existsByEmiScheduleEmiId(
                    emi.getEmiId())) {
                continue;
            }

            Penalty penalty =
                    Penalty.builder()
                            .penaltyAmount(500.0)
                            .reason("Late EMI Payment")
                            .penaltyDate(LocalDate.now())
                            .emiSchedule(emi)
                            .build();

            penaltyRepository.save(penalty);

            notificationService.createNotification(
                    emi.getLoan()
                            .getLoanApplication()
                            .getCustomer()
                            .getUser()
                            .getUserId(),

                    "Penalty Added",

                    "₹500 penalty added for EMI "
                            + emi.getEmiNumber());

            auditLogRepository.save(

                    AuditLog.builder()

                            .action("PENALTY_CREATED")

                            .performedBy(
                                    "SYSTEM")

                            .description(
                                    "Penalty created for EMI "
                                            + emi.getEmiNumber())

                            .actionTime(
                                    LocalDateTime.now())

                            .build());
        }
    }
}