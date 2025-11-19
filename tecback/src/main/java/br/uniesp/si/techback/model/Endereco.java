package br.uniesp.si.techback.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "endereço")


public class Endereco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String endereco;

    @Column(columnDefinition = "TEXT")
    private String nomeResidencia;

    @Column(name = "numero_da_residencia")
    private int numeroResidencia;

    @Column(length = 10)
    private int cep;
}
