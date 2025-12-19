package myprojects.Inventory_Management_System.Entities;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Data
@Table(name="Products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;
    private int quantity;
    private BigDecimal costPrice;
    private BigDecimal sellingPrice;
    private int warrantyPeriod;

    @Column(unique = true)
    private String sku;

    @Enumerated(EnumType.STRING)
    private WarrantyUnit warrantyUnit;
}
