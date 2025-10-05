package supply_chain.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
import supply_chain.service.OrdersService;

@RestController
@RequestMapping("/api/orders")
public class OrdersController {
	@Autowired
    private OrdersService ordersService;

    // Save order
    @PostMapping
    public ResponseEntity<ResponseStructure<Orders>> saveOrders(@RequestBody Orders orders) {
        return ordersService.saveOrders(orders);
    }

    // Fetch all orders
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Orders>>> getAllOrders() {
        return ordersService.getAllOrders();
    }

    // Fetch order by ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Orders>> getOrdersById(@PathVariable Integer id) {
        return ordersService.getOrdersById(id);
    }

    // Update order
    @PutMapping
    public ResponseEntity<ResponseStructure<Orders>> updateOrders(@RequestBody Orders orders) {
        return ordersService.updateOrders(orders);
    }

    // Delete order
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteOrders(@PathVariable Integer id) {
        return ordersService.deleteOrders(id);
    }
    
    // Get order by tracking number
    @GetMapping("/tracking/{trackingNumber}")
    public ResponseEntity<ResponseStructure<Orders>> getOrderByTrackingNumber(@PathVariable String trackingNumber) {
        return ordersService.getOrderByTrackingNumber(trackingNumber);
    }

    // Get orders with amount greater than
    @GetMapping("/amount/{totalAmount}")
    public ResponseEntity<ResponseStructure<List<Orders>>> getOrdersWithAmount(@PathVariable Double totalAmount) {
        return ordersService.getOrdersWithAmount(totalAmount);
    }

    // Get orders by status
    @GetMapping("/status/{status}")
    public ResponseEntity<ResponseStructure<List<Orders>>> getOrdersByStatus(@PathVariable String status) {
        return ordersService.getOrdersByStatus(status);
    }

    // Get orders by customer
    @PostMapping("/byCustomer")
    public ResponseEntity<ResponseStructure<List<Orders>>> getOrdersByCustomer(@RequestBody Customer customer) {
        return ordersService.getOrdersByCustomer(customer);
    }
}
