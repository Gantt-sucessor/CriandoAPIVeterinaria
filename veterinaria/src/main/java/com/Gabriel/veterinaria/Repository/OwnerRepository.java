package com.Gabriel.veterinaria.Repository;

import com.Gabriel.veterinaria.Model.OwnerModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerRepository extends JpaRepository<OwnerModel, Long> {

    boolean existsByCpf(String cpf);
}
