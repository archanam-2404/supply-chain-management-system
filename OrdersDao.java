package supply_chain.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import supply_chain.entity.Customer;
import supply_chain.entity.Orders;
import supply_chain.repository.OrdersRepository;

@Repository
public class OrdersDao {

	@Autowired
    private OrdersRepository ordersRepository;

    // Save order record
    public Orders saveOrders(Orders orders) {
        return ordersRepository.save(orders);
    }

    // Get all orders
    public List<Orders> getAllOrders() {
        return ordersRepository.findAll();
    }

    // Get order by ID
    public Optional<Orders> getOrdersById(int id) {
        return ordersRepository.findById(id);
    }

    // Delete order by ID
    public void deleteOrders(int id) {
        ordersRepository.deleteById(id);
    }
    
    // Custom methods

    public Optional<Orders> getOrderByTrackingNumber(String trackingNumber) {
        return ordersRepository.findByTrackingNumber(trackingNumber);
    }

    public List<Orders> getOrdersWithAmount(Double totalAmount) {
        return ordersRepository.getOrdersWithAmount(totalAmount);
    }

    public List<Orders> getOrdersByStatus(String status) {
        return ordersRepository.getOrdersByStatus(status);
    }

    public List<Orders> getOrdersByCustomer(Customer customer) {
        return ordersRepository.getOrdersByCustomer(customer);
    }
}
