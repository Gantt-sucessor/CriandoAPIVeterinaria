package com.Gabriel.veterinaria.Repository;

import com.Gabriel.veterinaria.Model.PetModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository extends JpaRepository<PetModel, Long> {
}
