package com.Gabriel.veterinaria.Controller;

import com.Gabriel.veterinaria.Model.OwnerModel;
import com.Gabriel.veterinaria.Service.OwnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/owners")
@RequiredArgsConstructor
public class OwnerController {

    private final OwnerService ownerService;

    @GetMapping
    public ResponseEntity<List<OwnerModel>> findAll(){
        return ResponseEntity.ok(ownerService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OwnerModel> findById(@PathVariable Long id){
        return ResponseEntity.ok(ownerService.findById(id));
    }

    @PostMapping
    public ResponseEntity<OwnerModel> save (@RequestBody OwnerModel owner){
        return ResponseEntity.ok(ownerService.save(owner));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        ownerService.delete(id);
        return ResponseEntity.ok().build();
    }
}
