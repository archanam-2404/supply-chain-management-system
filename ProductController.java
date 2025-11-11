package supply_chain.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import supply_chain.dto.ResponseStructure;
import supply_chain.entity.Product;
import supply_chain.entity.Supplier;
import supply_chain.service.ProductService;

@RestController
@RequestMapping("/api/product")
public class ProductController {


    @Autowired
    private ProductService productService;
	
	//save product
	@PostMapping
	public ResponseEntity<ResponseStructure<Product>> saveProduct(@RequestBody Product product)
	{
		return productService.saveProduct(product);
	}
	
//	Fetch All Product
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Product>>> getAllProduct(){
		return productService.getAllProduct();
	}
	

//	Fetch By Id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Product>> getProductById(@PathVariable Integer id) {
		return productService.getProductById(id);	
	} 
	
	
//	Update the product
	@PutMapping
	public ResponseEntity<ResponseStructure<Product>> updateProduct(@RequestBody Product product) {
		return productService.updateProduct(product);
	}
	
//	Delete product
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteProduct(@PathVariable Integer id) {
		
		return productService.deleteProduct(id);
	}
	
	//pagination and Sorting
	@GetMapping("/page/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Product>>> getProductByPaginationAndSorting(@PathVariable int pageNumber, @PathVariable int pageSize, @PathVariable String field){
		return productService.getProductByPaginationAndSorting(pageNumber,pageSize,field);
	}
	
	// Get products by supplier
    @GetMapping("/bysupplier/{supplierId}")
    public ResponseEntity<ResponseStructure<List<Product>>> getProductsBySupplier(@PathVariable int supplierId) {
        Supplier supplier = new Supplier();
        supplier.setId(supplierId);
        return productService.getProductsBySupplier(supplier);
    }

    // Get products by stock quantity
    @GetMapping("/bystock/{stockQuantity}")
    public ResponseEntity<ResponseStructure<List<Product>>> getProductsByStockQuantity(@PathVariable Integer stockQuantity) {
        return productService.getProductsByStockQuantity(stockQuantity);
    }
}
