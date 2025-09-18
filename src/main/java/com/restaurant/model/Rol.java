package com.restaurant.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Rol {
    @Id
    @EqualsAndHashCode.Include
    private int id;

    @Column(nullable = false, length = 50)
    private String nombre;

    @OneToMany(mappedBy = "role")
    private List<Usuario> usuarios;
}
