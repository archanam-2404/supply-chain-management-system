package supply_chain.dao;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import supply_chain.entity.Supplier;
import supply_chain.repository.SupplierRepository;

@Repository
public class SupplierDao {


	
	//save supplier record
	@Autowired
	private SupplierRepository supplierRepository;
	
	public Supplier saveSupplier(Supplier supplier)
	{
		return supplierRepository.save(supplier);
	}
	
	//get all supplier
	
		public List<Supplier> getAllSupplier()
		{
			List<Supplier> supplier = supplierRepository.findAll();
			return supplier;
		}
		
		// get supplier by id
		public Optional <Supplier>getSupplierById(int id)
		{
			return supplierRepository.findById(id);
		}
		
		
//		//update supplier
//		public Optional <Supplier>updateSupplier(int id)
//		{
//			return supplierRepository.findById(id);
//		}
		
		
		//delete supplier by id
		public void deleteSupplier(int id)
		{
			supplierRepository.deleteById(id);
		}


		
		//pagination and sorting
		public Page <Supplier> getSupplierByPaginationAndSorting(int pageNumber,int pageSize, String field)
		{
			return supplierRepository.findAll(PageRequest.of(pageNumber,pageSize,Sort.by(field).descending()));
		}

}
