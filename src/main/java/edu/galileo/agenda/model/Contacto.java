package edu.galileo.agenda.model;

import lombok.Data;
import javax.persistence.*;

@Entity
@Table(name = "Contacto")
@Data
public class Contacto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // genera el id automáticamente
    private Integer id;
    @Column
    private String nombre;
    @Column
    private String direccion;
    @Column
    private String telefono;
}
