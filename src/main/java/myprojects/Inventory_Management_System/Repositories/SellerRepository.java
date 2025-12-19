package myprojects.Inventory_Management_System.Repositories;

import myprojects.Inventory_Management_System.Entities.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SellerRepository extends JpaRepository<Seller,Long> {


}
