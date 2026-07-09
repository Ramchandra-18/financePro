package com.financepro.financepro.scheduler;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.financepro.financepro.entity.EmiSchedule;
import com.financepro.financepro.service.PenaltyService;
import com.financepro.financepro.repository.EmiScheduleRepository;

@Component
public class PenaltyScheduler {

    @Autowired
    private EmiScheduleRepository emiRepository;

    @Autowired
    private PenaltyService penaltyService;

    @Scheduled(cron = "0 0 1 * * *")
    public void generatePenalties() {

        List<EmiSchedule> emis =
                emiRepository.findAll();

        for (EmiSchedule emi : emis) {

            if (!emi.isPaid()
                    && emi.getDueDate()
                    .isBefore(LocalDate.now())) {

                try {

                    penaltyService
                            .createPenalty(
                                    emi.getEmiId());

                } catch (Exception e) {

                    // Skip duplicates
                }
            }
        }

        System.out.println(
                "Penalty Scheduler Executed");
    }
}