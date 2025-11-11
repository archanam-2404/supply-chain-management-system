package supply_chain.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import supply_chain.dao.ProductDao;
import supply_chain.dto.ResponseStructure;
import supply_chain.entity.Product;
import supply_chain.entity.Supplier;
import supply_chain.exception.NoRecordAvailableException;
import supply_chain.repository.SupplierRepository;

@Service
public class ProductService {

	@Autowired
	private ProductDao productDao;

	@Autowired
	private SupplierRepository supplierRepository;

	// save product
	public ResponseEntity<ResponseStructure<Product>> saveProduct(Product product) {

		ResponseStructure<Product> response = new ResponseStructure<>();
		Optional<Supplier> opt = supplierRepository.findById(product.getSupplier().getId());
		if (opt.isPresent()) {
			product.setSupplier(opt.get());
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("product record saved");
			response.setData(productDao.saveProduct(product));
			return new ResponseEntity<ResponseStructure<Product>>(response, HttpStatus.CREATED);
		} else {
			throw new NoRecordAvailableException("No Record Found");
		}
	}

	//	Fetch All Record
	public ResponseEntity<ResponseStructure<List<Product>>> getAllProduct() {
		ResponseStructure<List<Product>> response = new ResponseStructure<>();
		List<Product> product = productDao.getAllProduct();

		if (product.isEmpty()) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("No records found");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<List<Product>>>(response, HttpStatus.NOT_FOUND);

		} else {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All records found");
			response.setData(product);
			return new ResponseEntity<ResponseStructure<List<Product>>>(response, HttpStatus.OK);
		}

	}

	// fetch record based on id
	public ResponseEntity<ResponseStructure<Product>> getProductById(int id) {

		ResponseStructure<Product> response = new ResponseStructure<>();
		Optional<Product> opt = productDao.getProductById(id);

		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Records Found");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Product>>(response, HttpStatus.OK);
		}

		else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Records Not Found");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<Product>>(response, HttpStatus.NOT_FOUND);
		}

	}

	//update product
	public ResponseEntity<ResponseStructure<Product>> updateProduct(Product product) {
		ResponseStructure<Product> response = new ResponseStructure<>();

		Optional<Product> opt = productDao.getProductById(product.getId());

		if (opt.isPresent()) {
			Product updateProduct = productDao.saveProduct(product);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Record Updated Successfully");
			response.setData(updateProduct);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("product ID Not Found");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		}
	}

	//delete product
	public ResponseEntity<ResponseStructure<String>> deleteProduct(Integer id) {
		ResponseStructure<String> response = new ResponseStructure<>();
		Optional<Product> opt = productDao.getProductById(id);

		if (opt.isPresent()) {
			productDao.deleteProduct(id);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Successful Deletion");
			response.setData("Record with id : " + id + " has been deleted");
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Id is Invalid");
			response.setData("Record with id : " + id + " is not available in database");
			return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		}
	}

	//Pagination and sorting
	public ResponseEntity<ResponseStructure<Page<Product>>> getProductByPaginationAndSorting(int pageNumber,
			int pageSize, String field) {
		Page<Product> pages = productDao.getProductByPaginationAndSorting(pageNumber, pageSize, field);
		ResponseStructure<Page<Product>> response = new ResponseStructure<>();

		if (!pages.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Supplier record retrived");
			response.setData(pages);

			return new ResponseEntity<ResponseStructure<Page<Product>>>(response, HttpStatus.OK);
		} else {
			throw new NoRecordAvailableException("No record");
		}
	}

	// Get products by supplier
	public ResponseEntity<ResponseStructure<List<Product>>> getProductsBySupplier(Supplier supplier) {
		List<Product> products = productDao.getProductBySupplier(supplier);
		ResponseStructure<List<Product>> response = new ResponseStructure<>();

		if (!products.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Products fetched by supplier");
			response.setData(products);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			throw new NoRecordAvailableException("No products found for this supplier");
		}
	}

	// Get products by stock quantity
	public ResponseEntity<ResponseStructure<List<Product>>> getProductsByStockQuantity(Integer stockQuantity) {
		List<Product> products = productDao.getProductByStockQuantity(stockQuantity);
		ResponseStructure<List<Product>> response = new ResponseStructure<>();

		if (!products.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Products fetched by stock quantity");
			response.setData(products);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			throw new NoRecordAvailableException("No products found with stock quantity " + stockQuantity);
		}
	}
}
