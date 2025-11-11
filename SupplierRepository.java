package supply_chain.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import supply_chain.entity.Supplier;


public interface SupplierRepository extends JpaRepository<Supplier, Integer>{

	
}
