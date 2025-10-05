package supply_chain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import supply_chain.entity.Product;
import supply_chain.entity.Supplier;


public interface ProductRepository extends JpaRepository<Product, Integer>
{
	//getProductBySupplierId
		@Query("select p from Product p where p.supplier = ?1")
		List<Product> getProductBySupplierId(Supplier supplier);
		
		//getProductByStockQuantity
		List<Product> findByStockQuantity(Integer stockQuantity);
}
