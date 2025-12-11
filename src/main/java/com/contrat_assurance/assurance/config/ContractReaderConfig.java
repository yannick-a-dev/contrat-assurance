package com.contrat_assurance.assurance.config;

import com.contrat_assurance.assurance.model.Contract;
import com.contrat_assurance.assurance.repo.ContractRepository;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.data.RepositoryItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Sort;

import java.util.Collections;

@Configuration
public class ContractReaderConfig {

    private final ContractRepository contractRepository;


    public ContractReaderConfig(ContractRepository contractRepository) {
        this.contractRepository = contractRepository;
    }

    @Bean
    public ItemReader<Contract> contractReader() {
        RepositoryItemReader<Contract> reader = new RepositoryItemReader<>();
        reader.setRepository(contractRepository);
        reader.setMethodName("findByProcessedFalse");
        reader.setPageSize(10);
        reader.setSort(Collections.singletonMap("id", Sort.Direction.ASC));
        return reader;
    }
}
