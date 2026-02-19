package com.Gabriel.veterinaria.Service;
import com.Gabriel.veterinaria.Model.AppointmentModel;
import com.Gabriel.veterinaria.Repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository){
        this.appointmentRepository = appointmentRepository;
    }

    public List<AppointmentModel> findAll(){
        return appointmentRepository.findAll();
    }

    public AppointmentModel findById(Long id){
        return appointmentRepository.findById(id).orElseThrow();
    }

    public AppointmentModel save(AppointmentModel appointment){
        return appointmentRepository.save(appointment);
    }

    public void delete(Long id){
        appointmentRepository.deleteById(id);
    }

}
