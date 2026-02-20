package com.Gabriel.veterinaria.Service;

import com.Gabriel.veterinaria.Model.OwnerModel;
import com.Gabriel.veterinaria.Repository.OwnerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OwnerService {

    private final OwnerRepository ownerRepository;

    public OwnerService(OwnerRepository onwerRepository) {
        this.ownerRepository = onwerRepository;
    }

    public List<OwnerModel> findAll(){
        return ownerRepository.findAll();
    }

    public OwnerModel findById(Long id){
        return ownerRepository.findById(id).orElseThrow();
    }

    public OwnerModel save(OwnerModel owner){

        boolean cpfJaExiste = ownerRepository.existsByCpf(owner.getCpf());

        if (cpfJaExiste){
            throw new RuntimeException("CPF já cadastrado");
        }

        return ownerRepository.save(owner);
    }

    public void delete(Long id){
        ownerRepository.deleteById(id);
    }
}
