package com.pauloeduardoog.minicrm.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table (name= "contatos")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor

public class Contato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    private String tipo;
    private String valor;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name= "cliente_id")
    @JsonBackReference
    private Cliente cliente;




    
}
