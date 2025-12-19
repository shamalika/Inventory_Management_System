package myprojects.Inventory_Management_System.Services;

import myprojects.Inventory_Management_System.Entities.Seller;
import myprojects.Inventory_Management_System.Repositories.SellerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class SellerService {

    @Autowired
    private SellerRepository sellerRepository;

    public void addSeller(Seller seller){
        sellerRepository.save(seller);
    }

    public void deleteSellerById(Long id){
        sellerRepository.deleteById(id);
    }

    public BigDecimal getTotalSalesOfMonth(){


        return null;
    }

}
