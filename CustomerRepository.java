package supply_chain.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import supply_chain.entity.Customer;
import supply_chain.entity.Orders;


public interface CustomerRepository extends JpaRepository<Customer, Integer>
{
	//getCustomerByPhoneNumber
		Optional<Customer> findByPhone(Long phone);
		
		//findCustomerByOrder
		List<Customer> findByOrders(Orders order);
}
