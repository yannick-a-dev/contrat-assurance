package com.contrat_assurance.assurance.config;

import com.contrat_assurance.assurance.model.Contract;
import com.contrat_assurance.assurance.model.KPI;
import com.contrat_assurance.assurance.repo.KPIRepository;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class ContractProcessorConfig {

    private  final KPIRepository kpiRepository;

    public ContractProcessorConfig(KPIRepository kpiRepository) {
        this.kpiRepository = kpiRepository;
    }

    @Bean
    public ItemProcessor<Contract, Contract> contractProcessor() {
        return contract -> {
            double commission = contract.getAmount() * 0.1;
            System.out.println("Contract " + contract.getContractNumber() + " commission: " + commission);

            // Sauvegarder KPI
            KPI kpi = KPI.builder()
                    .metricName("commission")
                    .value(commission)
                    .date(LocalDate.now())
                    .contract(contract)
                    .build();
            kpiRepository.save(kpi);

            System.out.println("Contract " + contract.getContractNumber() + " will save KPI: " + kpi.getValue());

            contract.getKpis().add(kpi);
            contract.setProcessed(true);

            return contract;
        };
    }
}
