package myprojects.Inventory_Management_System.Repositories;

import myprojects.Inventory_Management_System.Entities.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;

@Repository
public interface SaleRepository extends JpaRepository<Sale,Long> {

    @Query("SELECT SUM(s.billingAmount) FROM Sale s WHERE s.seller.id = :sellerId AND s.billingDate BETWEEN :startDate AND :endDate ")
    BigDecimal getMonthlySalesAmount(Long sellerId, LocalDate startDate,LocalDate endDate);

    @Query("SELECT s FROM Sale s WHERE s.billNo = :billNo")
    Sale getSaleByBillNo(String billNo);

}
