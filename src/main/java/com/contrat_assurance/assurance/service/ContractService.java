package com.contrat_assurance.assurance.service;

import com.contrat_assurance.assurance.model.Contract;
import com.contrat_assurance.assurance.model.Partner;
import com.contrat_assurance.assurance.repo.ContractRepository;
import com.contrat_assurance.assurance.repo.PartnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContractService {

    private final ContractRepository contractRepository;
    private final PartnerRepository partnerRepository;

    // Méthode pour ingérer un fichier CSV
    public void ingestContracts(MultipartFile file) throws Exception {
        List<Contract> contracts = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            boolean firstLine = true;
            while ((line = br.readLine()) != null) {
                if (firstLine) { firstLine = false; continue; } // skip header

                String[] parts = line.split(",");
                if (parts.length < 3) continue;

                String clientName = parts[0];
                String contractNumber = parts[1];
                Double amount = Double.parseDouble(parts[2]);
                String partnerName = parts.length > 3 ? parts[3] : "Unknown";

                Partner partner = partnerRepository.findByName(partnerName)
                        .orElseGet(() -> partnerRepository.save(Partner.builder().name(partnerName).build()));

                contracts.add(Contract.builder()
                        .clientName(clientName)
                        .contractNumber(contractNumber)
                        .amount(amount)
                        .processed(false)
                        .partner(partner)
                        .build());
            }
        }
        contractRepository.saveAll(contracts);
    }

}