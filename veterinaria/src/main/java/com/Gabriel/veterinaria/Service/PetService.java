package com.Gabriel.veterinaria.Service;

import com.Gabriel.veterinaria.Model.PetModel;
import com.Gabriel.veterinaria.Repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    private final PetRepository petRepository;

    public PetService(PetRepository petRepository){
        this.petRepository = petRepository;
    }

    public List<PetModel> findAll(){
        return petRepository.findAll();
    }

    public PetModel findById(Long id){
        return petRepository.findById(id).orElseThrow();
    }

    public PetModel save(PetModel pet){
        return petRepository.save(pet);
    }

    public void delete(Long id){
        petRepository.deleteById(id);
    }
}
