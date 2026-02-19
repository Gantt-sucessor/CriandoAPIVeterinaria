package com.Gabriel.veterinaria.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "tb_cadastro_de_pet")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class PetModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Integer idade;

    //Um pet é relacionado a apenas um dono
    @ManyToOne()
    @JoinColumn(name = "owner_id")
    @JsonBackReference(value = "owner-pets")
    private OwnerModel owner;

    @OneToMany(mappedBy = "pet", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference(value = "pet-appointments")
    private List<AppointmentModel> appointments;
}
