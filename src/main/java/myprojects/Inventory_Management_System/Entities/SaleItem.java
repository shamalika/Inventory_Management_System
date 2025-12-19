package myprojects.Inventory_Management_System.Entities;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@Table(name="Saleitem")
public class SaleItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    @JoinColumn(name="sale_id")
    private Sale sale;

    private int quantity;
    private BigDecimal unitPrice;
    private BigDecimal subTotal;

    private LocalDate warrantyExpiryDate;
}
