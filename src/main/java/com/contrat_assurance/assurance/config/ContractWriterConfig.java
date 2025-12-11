package com.contrat_assurance.assurance.config;

import com.contrat_assurance.assurance.model.Contract;
import com.contrat_assurance.assurance.repo.ContractRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ContractWriterConfig {

    private final ContractRepository contractRepository;

    public ContractWriterConfig(ContractRepository contractRepository) {
        this.contractRepository = contractRepository;
    }

    @Bean
    public ItemWriter<Contract> contractWriter() {
        return (Chunk<? extends Contract> chunk) -> {
            contractRepository.saveAll(chunk.getItems());
        };
    }
}
