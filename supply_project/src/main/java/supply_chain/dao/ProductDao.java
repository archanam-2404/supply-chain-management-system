package supply_chain.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import supply_chain.entity.Product;
import supply_chain.entity.Supplier;
import supply_chain.repository.ProductRepository;
import supply_chain.repository.SupplierRepository;

@Repository
public class ProductDao {

	
	//save product record
		@Autowired
		private ProductRepository productRepository;
		
		public Product saveProduct(Product product)
		{
			return productRepository.save(product);
		}
		
		//get all products
		
			public List<Product> getAllProduct()
			{
				List<Product> product = productRepository.findAll();
				return product;
			}
			
			// get product  by id
			public Optional <Product>getProductById(int id)
			{
				return productRepository.findById(id);
			}
			
			
//			//update product
//			public Optional <Product>updateProduct(int id)
//			{
//				return productRepository.findById(id);
//			}
			
			
			//delete product by id
			public void deleteProduct(int id)
			{
				productRepository.deleteById(id);
			}
			

			//pagination and sorting
			public Page <Product> getProductByPaginationAndSorting(int pageNumber,int pageSize, String field)
			{
				return productRepository.findAll(PageRequest.of(pageNumber,pageSize,Sort.by(field).descending()));
			}
			
			
			 // Get product by Supplier
		    public List<Product> getProductBySupplier(Supplier supplier) {
		        return productRepository.getProductBySupplierId(supplier);
		    }

		    // Get product by stock quantity
		    public List<Product> getProductByStockQuantity(Integer stockQuantity) {
		        return productRepository.findByStockQuantity(stockQuantity);
		    }


}
