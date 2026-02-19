package com.Gabriel.veterinaria.Repository;

import com.Gabriel.veterinaria.Model.AppointmentModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<AppointmentModel, Long> {
}
