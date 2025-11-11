package supply_chain.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import supply_chain.dao.SupplierDao;
import supply_chain.dto.ResponseStructure;
import supply_chain.entity.Product;
import supply_chain.entity.Supplier;
import supply_chain.exception.NoRecordAvailableException;

@Service
public class SupplierService {

	@Autowired
	private SupplierDao supplierDao;
	
	
	//save supplier
	public ResponseEntity<ResponseStructure<Supplier>> saveSupplier(Supplier supplier)
	{
		ResponseStructure<Supplier> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Supplier record saved");
		response.setData(supplierDao.saveSupplier(supplier));
		return new ResponseEntity<ResponseStructure<Supplier>>(response,HttpStatus.CREATED);
	}
	
//	Fetch All Record
	public ResponseEntity<ResponseStructure<List<Supplier>>> getAllSupplier(){
		ResponseStructure<List<Supplier>> response = new ResponseStructure<>();
	    List<Supplier> supplier = supplierDao.getAllSupplier();

	    if (supplier.isEmpty()) {
	        response.setStatusCode(HttpStatus.NOT_FOUND.value());
	        response.setMessage("No records found");
	        response.setData(null);
	        return  new ResponseEntity<ResponseStructure<List<Supplier>>>(response, HttpStatus.NOT_FOUND);

	    } else {
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("All records found");
	        response.setData(supplier);
	        return  new ResponseEntity<ResponseStructure<List<Supplier>>>(response, HttpStatus.OK);
	    }

	   	}
	

	// fetch record based on id
public ResponseEntity<ResponseStructure<Supplier>> getSupplierById( int id) {
		
		ResponseStructure<Supplier> response = new ResponseStructure<>();
		Optional<Supplier> opt = supplierDao.getSupplierById(id);
		
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Records Found");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Supplier>>(response, HttpStatus.OK);
		}
			
		
		else {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Records Not Found");
			response.setData(null);
			return new ResponseEntity<ResponseStructure<Supplier>>(response, HttpStatus.NOT_FOUND);
		}
			
		
	} 

//update supplier
public ResponseEntity<ResponseStructure<Supplier>> updateSupplier(Supplier supplier) {
  ResponseStructure<Supplier> response = new ResponseStructure<>();

  Optional<Supplier> opt = supplierDao.getSupplierById(supplier.getId());

  if (opt.isPresent()) {
	  Supplier updateSupplier = supplierDao.saveSupplier(supplier); 
      response.setStatusCode(HttpStatus.OK.value());
      response.setMessage("Record Updated Successfully");
      response.setData(updateSupplier);
      return new ResponseEntity<>(response, HttpStatus.OK);
  } else {
      response.setStatusCode(HttpStatus.NOT_FOUND.value());
      response.setMessage("Supplier ID Not Found");
      response.setData(null);
      return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
  }
}

//delete supplier
public ResponseEntity<ResponseStructure<String>> deleteSupplier(Integer id) {
  ResponseStructure<String> response = new ResponseStructure<>();
  Optional<Supplier> opt = supplierDao.getSupplierById(id);

  if (opt.isPresent()) {
	  supplierDao.deleteSupplier(id);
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

//get supplier by product
	public ResponseEntity<ResponseStructure<Supplier>> getSupplierByProduct(Product product){
		Supplier supplier = product.getSupplier();		
		ResponseStructure<Supplier> response = new ResponseStructure<>();
		
		if(supplier!=null) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Supplier records found");
			response.setData(supplier);
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else
		{
			throw new NoRecordAvailableException("No supplier found for this product");

		}
	}
	
	//Pagination and sorting
			public ResponseEntity<ResponseStructure<Page<Supplier>>> getSupplierByPaginationAndSorting(int pageNumber, int pageSize, String field){
				Page<Supplier> pages = supplierDao.getSupplierByPaginationAndSorting(pageNumber, pageSize, field);
				ResponseStructure<Page<Supplier>> response = new ResponseStructure<>();
				
				if(!pages.isEmpty())
				{
					response.setStatusCode(HttpStatus.OK.value());
					response.setMessage("Supplier record retrived");
					response.setData(pages);
					
					return new ResponseEntity<ResponseStructure<Page<Supplier>>>(response, HttpStatus.OK);
				}
				else 
				{
					throw new NoRecordAvailableException("No record");
				}
			}
}
