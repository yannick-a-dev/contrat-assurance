package com.contrat_assurance.assurance.repo;

import com.contrat_assurance.assurance.model.Contract;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ContractRepository extends JpaRepository<Contract, Long> {
    Slice<Contract> findByProcessedFalse(Pageable pageable);
}
