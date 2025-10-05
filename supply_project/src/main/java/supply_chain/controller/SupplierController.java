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
import supply_chain.entity.Customer;
import supply_chain.entity.Orders;
import supply_chain.entity.Product;
import supply_chain.entity.Supplier;
import supply_chain.service.SupplierService;

@RestController
@RequestMapping("/api/supplier")
public class SupplierController {

	@Autowired
	private SupplierService supplierService;
	
	
	//save supplier
	@PostMapping
	public ResponseEntity<ResponseStructure<Supplier>> saveSupplier(@RequestBody Supplier supplier)
	{
		return supplierService.saveSupplier(supplier);
	}
	
//	Fetch All Record
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Supplier>>> getAllSupplier(){
		return supplierService.getAllSupplier();
	}
	
	
//	Fetch By Id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Supplier>> getSupplierById(@PathVariable Integer id) {
		return supplierService.getSupplierById(id);	
	} 
	
	
//	Update the Record
	@PutMapping
	public ResponseEntity<ResponseStructure<Supplier>> updateSupplier(@RequestBody Supplier supplier) {
		return supplierService.updateSupplier(supplier);
	}
	
//	Delete supplier
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteSupplier(@PathVariable Integer id) {
		
		return supplierService.deleteSupplier(id);
	}
	
	
}
