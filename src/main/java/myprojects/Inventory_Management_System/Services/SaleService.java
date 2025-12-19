package myprojects.Inventory_Management_System.Services;

import myprojects.Inventory_Management_System.Entities.Sale;
import myprojects.Inventory_Management_System.Repositories.ProductRepository;
import myprojects.Inventory_Management_System.Repositories.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;


@Service
public class SaleService {

    @Autowired
    private SaleRepository salesRepository;
    @Autowired
    private ProductRepository productRepository;

    public BigDecimal getCurrentMonthlySales(Long sellerId){

        LocalDate today = LocalDate.now();
        LocalDate firstOfMonth = today.withDayOfMonth(1);

        BigDecimal Amount =  salesRepository.getMonthlySalesAmount(sellerId,firstOfMonth,today);

        return Amount != null ? Amount : BigDecimal.ZERO;
    }

    public String makeSale(Sale sale){

        BigDecimal totalBillAmount = BigDecimal.ZERO;



        return "Sale done Successfully";

    }

    public String deleteSale(Long id){
        salesRepository.deleteById(id);
        return "Sale deleted Successfully";
    }

    public Sale getSaleByBillNo(String billNo){

        return salesRepository.getSaleByBillNo(billNo);
    }



}
