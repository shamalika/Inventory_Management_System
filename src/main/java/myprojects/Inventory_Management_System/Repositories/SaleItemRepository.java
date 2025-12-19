package myprojects.Inventory_Management_System.Repositories;

import myprojects.Inventory_Management_System.Entities.SaleItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface SaleItemRepository extends JpaRepository<SaleItem, Long> {

    @Query("SELECT SUM(s.quantity) FROM SaleItem s WHERE s.product.sku = :sku")
    Integer getTotalQuantitySold(String sku);
}