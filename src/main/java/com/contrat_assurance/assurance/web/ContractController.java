package com.contrat_assurance.assurance.web;

import com.contrat_assurance.assurance.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/contracts")
@RequiredArgsConstructor
public class ContractController {

    private final ContractService contractService;
    private final JobLauncher jobLauncher;
    private final Job job;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadContracts(@RequestParam("file") MultipartFile file) {
        try {
            // 1️⃣ Ingestion du CSV
            contractService.ingestContracts(file);

            // 2️⃣ Lancement du batch
            jobLauncher.run(job, new JobParameters());

            return ResponseEntity.ok("Fichier ingéré et batch lancé avec succès !");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Erreur : " + e.getMessage());
        }
    }
}
