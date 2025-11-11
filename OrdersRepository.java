package supply_chain.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import supply_chain.entity.Customer;
import supply_chain.entity.Orders;

public interface OrdersRepository extends JpaRepository<Orders, Integer>{

	//getOrderByTrackingNumber
		Optional<Orders> findByTrackingNumber(String trackingNumber);
		
		//getOrdersWithAmount
		@Query("select o from Orders o where o.totalAmount > ?1")
		List<Orders> getOrdersWithAmount(Double totalAmount);
		
		//getOrdersByStatus
		@Query("select o from Orders o where o.status = ?1")
		List<Orders> getOrdersByStatus(String status);
		
		
		//getOrdersByCustomer
		@Query("select o from Orders o where o.customer = ?1")
		List<Orders> getOrdersByCustomer(Customer customer);
}
