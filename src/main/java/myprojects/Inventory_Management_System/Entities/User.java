package myprojects.Inventory_Management_System.Entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="Users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nameOfUser;

    @Column(unique = true)
    private String nicNumber;
}
