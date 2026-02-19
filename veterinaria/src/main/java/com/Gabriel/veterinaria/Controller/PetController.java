package com.Gabriel.veterinaria.Controller;

import com.Gabriel.veterinaria.Model.PetModel;
import com.Gabriel.veterinaria.Service.PetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("pets")
@RequiredArgsConstructor
public class PetController {

    private final PetService petService;

    @GetMapping
    public ResponseEntity<List<PetModel>> findAll(){
        return ResponseEntity.ok(petService.findAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<PetModel> findById(@PathVariable Long id){
        return ResponseEntity.ok(petService.findById(id));
    }

    @PostMapping
    public ResponseEntity<PetModel> save(@RequestBody PetModel pet){
        return ResponseEntity.ok(petService.save(pet));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        petService.delete(id);
        return ResponseEntity.ok().build();
    }

}
